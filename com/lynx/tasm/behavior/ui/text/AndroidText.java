package com.lynx.tasm.behavior.ui.text;

import X.C0XNL;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.RemoteException;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.TextHelper;
import com.lynx.tasm.behavior.shadow.text.TextUpdateBundle;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.service.ILynxSystemInvokeService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class AndroidText extends AndroidView implements ActionMode.Callback {
    public static WeakReference<AndroidText> sWeakSelectingAndroidText;
    public ActionMode mActionMode;
    public CheckForLongPress mCheckForLongPress;
    public int mDefaultHandlePlatformLength;
    public boolean mEnableCustomContextMenu;
    public boolean mEnableCustomTextSelection;
    public boolean mEnableTextSelection;
    public final PointF mEndHandlerPos;
    public int mHandleSize;
    public boolean mHasImage;
    public Paint mHighlightPaint;
    public Path mHighlightPath;
    public boolean mIsAdjustEndPos;
    public boolean mIsAdjustStartPos;
    public boolean mIsBindSelectionChange;
    public boolean mIsForward;
    public boolean mIsInSelection;
    public boolean mIsJustify;
    public boolean mIsShowEndHandle;
    public boolean mIsShowStartHandle;
    public int mLastSelectEnd;
    public int mLastSelectStart;
    public boolean mNeedDrawStroke;
    public CharSequence mOriginText;
    public int mOverflow;
    public Picture mOverflowPicture;
    public boolean mOverflowPictureDirty;
    public int mSelectEnd;
    public final PointF mSelectEndPos;
    public int mSelectStart;
    public final PointF mSelectStartPos;
    public Drawable mSelectionLeftCursor;
    public Drawable mSelectionRightCursor;
    public boolean mShouldResponseMove;
    public int mSign;
    public final PointF mStartHandlerPos;
    public Layout mTextLayout;
    public int mTextSelectionColor;
    public int mTextSelectionHandleColor;
    public PointF mTextTranslateOffset;
    public TextUpdateBundle mTextUpdateBundle;

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_text_AndroidText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setTextGradient(ReadableArray readableArray) {
    }

    public CharSequence getOriginText() {
        return this.mOriginText;
    }

    public Layout getTextLayout() {
        return this.mTextLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dispatchDetachImageSpan();
    }

    private void hideToolbar() {
        ActionMode actionMode;
        if (!this.mEnableCustomContextMenu && (actionMode = this.mActionMode) != null) {
            actionMode.finish();
            this.mActionMode = null;
        }
    }

    private void removeCheckLongPressCallback() {
        CheckForLongPress checkForLongPress = this.mCheckForLongPress;
        if (checkForLongPress == null) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, checkForLongPress);
        this.mCheckForLongPress = null;
    }

    private void showToolbar() {
        if (this.mEnableCustomContextMenu) {
            return;
        }
        startActionMode(this, 1);
    }

    public CharSequence getText() {
        Layout layout = this.mTextLayout;
        if (layout != null) {
            return layout.getText();
        }
        return null;
    }

    private void performSelectAll() {
        updateSelectionRange(0, this.mTextLayout.getText().length());
        updateSelectStartEnd();
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mHasImage && (getText() instanceof Spanned)) {
            AbsInlineImageSpan.possiblyUpdateInlineImageSpans((Spanned) getText(), this);
        }
    }

    public void release() {
        if (this.mHasImage && (getText() instanceof Spanned)) {
            AbsInlineImageSpan.possiblyUpdateInlineImageSpans((Spanned) getText(), null);
        }
    }

    public final class CheckForLongPress implements Runnable {
        public CallbackRunnable _d_p;
        public final float mX;
        public final float mY;

        @Override // java.lang.Runnable
        public void run() {
            AndroidText androidText = AndroidText.this;
            androidText.mIsInSelection = true;
            androidText.mSelectStartPos.set(this.mX, this.mY);
            AndroidText.this.mSelectEndPos.set(this.mX, this.mY);
            AndroidText androidText2 = AndroidText.this;
            int offsetForPosition = androidText2.getOffsetForPosition(this.mX, this.mY);
            androidText2.mSelectStart = offsetForPosition;
            androidText2.mSelectEnd = offsetForPosition;
            AndroidText androidText3 = AndroidText.this;
            androidText3.mIsAdjustEndPos = true;
            androidText3.requestDisallowInterceptTouchEvent(true);
            AndroidText.this.mCheckForLongPress = null;
        }

        public CheckForLongPress(float f, float f2) {
            this.mX = f;
            this.mY = f2;
        }
    }

    private void clearOtherSelection() {
        AndroidText androidText;
        if (this.mEnableCustomTextSelection) {
            return;
        }
        WeakReference<AndroidText> weakReference = sWeakSelectingAndroidText;
        if (weakReference != null && (androidText = weakReference.get()) != null && androidText != this) {
            androidText.clearSelection();
            androidText.invalidate();
        }
        sWeakSelectingAndroidText = new WeakReference<>(this);
    }

    private void clearSelection() {
        removeCheckLongPressCallback();
        this.mIsAdjustStartPos = false;
        this.mIsAdjustEndPos = false;
        this.mSelectStartPos.set(-1.0f, -1.0f);
        this.mSelectEndPos.set(-1.0f, -1.0f);
        this.mSelectStart = -1;
        this.mSelectEnd = -1;
        this.mLastSelectStart = -1;
        this.mLastSelectEnd = -1;
        if (this.mIsInSelection) {
            onSelectionChange();
        }
        this.mIsInSelection = false;
        updateSelectionRange(this.mSelectStart, this.mSelectEnd);
        hideToolbar();
        this.mShouldResponseMove = false;
        this.mIsShowEndHandle = true;
        this.mIsShowStartHandle = true;
        Path path = this.mHighlightPath;
        if (path != null) {
            path.reset();
        }
    }

    private void dispatchDetachImageSpan() {
        if (this.mHasImage && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
                absInlineImageSpan.onDetachedFromWindow();
                absInlineImageSpan.setCallback(null);
            }
        }
    }

    private void resetSelectionState() {
        this.mLastSelectEnd = -1;
        this.mLastSelectStart = -1;
        this.mSelectEnd = -1;
        this.mSelectStart = -1;
        this.mShouldResponseMove = false;
        this.mIsAdjustEndPos = false;
        this.mIsAdjustStartPos = false;
        this.mIsInSelection = false;
        this.mIsShowEndHandle = true;
        this.mIsShowStartHandle = true;
        this.mSelectStartPos.set(-1.0f, -1.0f);
        this.mSelectEndPos.set(-1.0f, -1.0f);
    }

    private void updateSelectStartEnd() {
        int iMin = Math.min(this.mSelectStart, this.mSelectEnd);
        this.mSelectEnd = Math.max(this.mSelectStart, this.mSelectEnd);
        this.mSelectStart = iMin;
        onSelectionChange();
        this.mSelectStartPos.set(getBottomPositionForOffset(this.mSelectStart, true));
        this.mSelectEndPos.set(getBottomPositionForOffset(this.mSelectEnd, false));
    }

    private void updateSelectionStyle() {
        Drawable drawable = this.mSelectionLeftCursor;
        int i = this.mHandleSize;
        drawable.setBounds(0, 0, i, i);
        Drawable drawable2 = this.mSelectionRightCursor;
        int i2 = this.mHandleSize;
        drawable2.setBounds(0, 0, i2, i2);
        this.mSelectionLeftCursor.setTint(this.mTextSelectionHandleColor);
        this.mSelectionRightCursor.setTint(this.mTextSelectionHandleColor);
        this.mHighlightPaint.setColor(this.mTextSelectionColor);
    }

    public String getSelectedText() {
        int i;
        int i2 = this.mSelectStart;
        if (i2 >= 0 && (i = this.mSelectEnd) > 0 && i > i2 && i <= this.mTextLayout.getText().length()) {
            return this.mTextLayout.getText().subSequence(this.mSelectStart, this.mSelectEnd).toString();
        }
        return "";
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.mHasImage && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
                absInlineImageSpan.onFinishTemporaryDetach();
            }
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.mHasImage && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
                absInlineImageSpan.onStartTemporaryDetach();
            }
        }
    }

    private void drawOverflowPicture() {
        if (this.mOverflowPictureDirty && this.mTextLayout != null) {
            Picture picture = this.mOverflowPicture;
            if (picture == null) {
                this.mOverflowPicture = new Picture();
            } else {
                picture.endRecording();
            }
            Canvas canvasBeginRecording = this.mOverflowPicture.beginRecording(this.mTextLayout.getWidth(), this.mTextLayout.getHeight());
            canvasBeginRecording.save();
            if (getClipBounds() != null) {
                canvasBeginRecording.clipRect(getClipBounds());
            }
            drawTextOnCanvas(canvasBeginRecording);
            if (this.mNeedDrawStroke) {
                TextHelper.drawTextStroke(this.mTextLayout, canvasBeginRecording);
            }
            canvasBeginRecording.restore();
            this.mOverflowPicture.endRecording();
            this.mOverflowPictureDirty = false;
        }
    }

    private void onSelectionChange() {
        String str;
        if (this.mIsBindSelectionChange && (getContext() instanceof LynxContext)) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.mSign, "selectionchange");
            lynxDetailEvent.addDetail("start", Integer.valueOf(this.mSelectStart));
            lynxDetailEvent.addDetail("end", Integer.valueOf(this.mSelectEnd));
            if (this.mIsForward) {
                str = "forward";
            } else {
                str = "backward";
            }
            lynxDetailEvent.addDetail("direction", str);
            ((LynxContext) getContext()).getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void performCopy() {
        int selectionStart = Selection.getSelectionStart(this.mTextLayout.getText());
        int selectionEnd = Selection.getSelectionEnd(this.mTextLayout.getText());
        if (selectionStart < selectionEnd) {
            ClipData clipDataNewPlainText = ClipData.newPlainText("Lynx-clipboard", this.mTextLayout.getText().subSequence(selectionStart, selectionEnd));
            ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
            if (iLynxSystemInvokeService != null) {
                try {
                    iLynxSystemInvokeService.setPrimaryClip(clipDataNewPlainText);
                } catch (RemoteException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("A RemoteException was encountered while calling systemInvokeService. ");
                    sb.append(e.getMessage());
                    LLog.e("AndroidText", StringBuilderCache.release(sb));
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) getContext().getSystemService(ClipboardManager.class), clipDataNewPlainText);
            }
        }
        clearSelection();
    }

    public ArrayList<Float>[] getHandlesInfo() {
        if (!this.mIsInSelection) {
            return new ArrayList[0];
        }
        ArrayList<Float> arrayList = new ArrayList<>();
        arrayList.add(Float.valueOf(this.mStartHandlerPos.x));
        arrayList.add(Float.valueOf(this.mStartHandlerPos.y));
        arrayList.add(Float.valueOf(50.0f));
        ArrayList<Float> arrayList2 = new ArrayList<>();
        arrayList2.add(Float.valueOf(this.mEndHandlerPos.x));
        arrayList2.add(Float.valueOf(this.mEndHandlerPos.y));
        arrayList2.add(Float.valueOf(50.0f));
        return new ArrayList[]{arrayList, arrayList2};
    }

    public void setCustomContextMenu(boolean z) {
        this.mEnableCustomContextMenu = z;
    }

    public void setCustomTextSelection(boolean z) {
        this.mEnableCustomTextSelection = z;
    }

    public void setEnableTextSelection(boolean z) {
        this.mEnableTextSelection = z;
    }

    public void setOverflow(int i) {
        this.mOverflow = i;
    }

    public Layout generateTextLayout(TextUpdateBundle textUpdateBundle) {
        return textUpdateBundle.getTextLayout();
    }

    public void setTextGradient(String str) {
        LLog.e("text-gradient", "setTextGradient(String) is deprecated, call this function has no effect");
    }

    public void updateSelectionBackgroundColor(int i) {
        if (i == 0) {
            i = 1714664933;
        }
        this.mTextSelectionColor = i;
    }

    public void updateSelectionHandleColor(int i) {
        if (i == 0) {
            i = -16614661;
        }
        this.mTextSelectionHandleColor = i;
    }

    public void updateSelectionHandleSize(int i) {
        if (i <= 0) {
            i = this.mDefaultHandlePlatformLength;
        }
        this.mHandleSize = i;
    }

    private void drawSelectHandle(Canvas canvas) {
        if (this.mIsShowStartHandle) {
            drawSelectStartCursor(canvas);
        }
        if (this.mIsShowEndHandle) {
            drawSelectEndCursor(canvas);
        }
    }

    private void drawText(Canvas canvas) {
        drawHighlight(canvas);
        drawTextOnCanvas(canvas);
        if (this.mNeedDrawStroke) {
            TextHelper.drawTextStroke(this.mTextLayout, canvas);
        }
        TextHelper.drawLine(canvas, this.mTextLayout);
    }

    private int getLineAtCoordinate(float f) {
        return this.mTextLayout.getLineForVertical((int) Math.min(getHeight() - 1, Math.max(0.0f, f)));
    }

    private void drawHighlight(Canvas canvas) {
        Path path;
        if (this.mIsInSelection && (path = this.mHighlightPath) != null && this.mHighlightPaint != null) {
            path.reset();
            this.mTextLayout.getSelectionPath(Math.min(this.mSelectStart, this.mSelectEnd), Math.max(this.mSelectStart, this.mSelectEnd), this.mHighlightPath);
            if (!this.mHighlightPath.isEmpty()) {
                canvas.drawPath(this.mHighlightPath, this.mHighlightPaint);
            }
        }
    }

    private void drawSelectEndCursor(Canvas canvas) {
        canvas.save();
        canvas.translate(this.mEndHandlerPos.x - (this.mSelectionRightCursor.getBounds().width() / 2.0f), this.mEndHandlerPos.y - (this.mSelectionRightCursor.getBounds().height() / 2.0f));
        this.mSelectionRightCursor.draw(canvas);
        canvas.restore();
    }

    private void drawSelectStartCursor(Canvas canvas) {
        canvas.save();
        canvas.translate(this.mStartHandlerPos.x - (this.mSelectionLeftCursor.getBounds().width() / 2.0f), this.mStartHandlerPos.y - (this.mSelectionLeftCursor.getBounds().height() / 2.0f));
        this.mSelectionLeftCursor.draw(canvas);
        canvas.restore();
    }

    private void drawTextOnCanvas(Canvas canvas) {
        if (this.mIsJustify && Build.VERSION.SDK_INT < 26) {
            TextHelper.drawText(canvas, this.mTextLayout, (getWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            this.mTextLayout.draw(canvas);
        }
    }

    private PointF getCenterPositionForOffset(int i) {
        if (i >= 0 && i <= this.mTextLayout.getText().length()) {
            int lineForOffset = this.mTextLayout.getLineForOffset(i);
            return new PointF(this.mTextLayout.getPrimaryHorizontal(i), (this.mTextLayout.getLineTop(lineForOffset) + this.mTextLayout.getLineBottom(lineForOffset)) / 2.0f);
        }
        return new PointF(0.0f, 0.0f);
    }

    private void initSelectionCursor(Context context) {
        this.mSelectionLeftCursor = context.getResources().getDrawable(R.drawable.__res_0x7f0844c5);
        this.mSelectionRightCursor = context.getResources().getDrawable(R.drawable.__res_0x7f0844c6);
        Paint paint = new Paint();
        this.mHighlightPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mHighlightPath = new Path();
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Path path;
        super.dispatchDraw(canvas);
        if (this.mIsInSelection && (path = this.mHighlightPath) != null && !path.isEmpty()) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.mTextTranslateOffset.x, getPaddingTop() + this.mTextTranslateOffset.y);
            drawSelectHandle(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (!UIThreadUtils.isOnUiThread()) {
            return;
        }
        if (this.mHasImage && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
                if (absInlineImageSpan.getDrawable() == drawable) {
                    invalidate();
                    this.mOverflowPictureDirty = true;
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mTextLayout != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.mTextTranslateOffset.x, getPaddingTop() + this.mTextTranslateOffset.y);
            if (this.mOverflow != 0) {
                drawOverflowPicture();
                canvas.drawPicture(this.mOverflowPicture);
            } else {
                drawText(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (this.mHasImage && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
                if (absInlineImageSpan.getDrawable() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    public AndroidText(Context context) {
        super(context);
        this.mIsForward = true;
        this.mSelectStart = -1;
        this.mSelectEnd = -1;
        this.mLastSelectStart = -1;
        this.mLastSelectEnd = -1;
        this.mSelectStartPos = new PointF(-1.0f, -1.0f);
        this.mSelectEndPos = new PointF(-1.0f, -1.0f);
        this.mStartHandlerPos = new PointF(-1.0f, -1.0f);
        this.mEndHandlerPos = new PointF(-1.0f, -1.0f);
        this.mIsInSelection = false;
        this.mIsAdjustStartPos = false;
        this.mIsAdjustEndPos = false;
        this.mCheckForLongPress = null;
        this.mShouldResponseMove = false;
        this.mIsShowStartHandle = true;
        this.mIsShowEndHandle = true;
        this.mOverflowPicture = new Picture();
        this.mOverflow = 0;
        this.mOverflowPictureDirty = true;
        setFocusable(true);
        setWillNotDraw(false);
        this.mTextSelectionColor = 1714664933;
        this.mTextSelectionHandleColor = -16614661;
        int iRound = Math.round(((LynxContext) context).getScreenMetrics().density * 15.0f);
        this.mDefaultHandlePlatformLength = iRound;
        this.mHandleSize = iRound;
    }

    public boolean com_lynx_tasm_behavior_ui_text_AndroidText__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mTextLayout != null && this.mEnableTextSelection && !this.mEnableCustomTextSelection) {
            float x = motionEvent.getX() - getPaddingLeft();
            float y = motionEvent.getY() - getPaddingTop();
            if (motionEvent.getAction() == 0) {
                performBeginSelection(x, y);
            } else if (motionEvent.getAction() == 2) {
                performMovingSelection(x, y);
            } else if (motionEvent.getAction() == 1 || this.mShouldResponseMove) {
                performEndSelection(x, y);
            } else {
                removeCheckLongPressCallback();
            }
            invalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTextBundle(TextUpdateBundle textUpdateBundle) {
        dispatchDetachImageSpan();
        this.mTextUpdateBundle = textUpdateBundle;
        this.mTextLayout = generateTextLayout(textUpdateBundle);
        this.mTextTranslateOffset = textUpdateBundle.getTextTranslateOffset();
        this.mHasImage = textUpdateBundle.hasImages();
        this.mNeedDrawStroke = textUpdateBundle.getNeedDrawStroke();
        this.mIsJustify = textUpdateBundle.isJustify();
        this.mOriginText = textUpdateBundle.getOriginText();
        if (this.mHasImage && (getText() instanceof Spanned)) {
            AbsInlineImageSpan.possiblyUpdateInlineImageSpans((Spanned) getText(), this);
        }
        if (this.mIsInSelection) {
            clearSelection();
        } else {
            resetSelectionState();
        }
        setContentDescription(this.mTextLayout.getText());
        invalidate();
        this.mOverflowPictureDirty = true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        this.mActionMode = actionMode;
        return false;
    }

    public void setBindSelectionChange(boolean z, int i) {
        this.mIsBindSelectionChange = z;
        this.mSign = i;
    }

    public int getOffsetForPosition(float f, float f2) {
        if (this.mTextLayout == null) {
            return -1;
        }
        return getOffsetAtCoordinate(getLineAtCoordinate(f2), f);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        if (menuItem.getItemId() == 65534) {
            performCopy();
        } else if (menuItem.getItemId() == 65533) {
            performSelectAll();
        }
        invalidate();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        menu.add(0, 65534, 0, R.string.__res_0x7f111f1f);
        menu.add(0, 65533, 1, R.string.__res_0x7f117a72);
        return true;
    }

    private void adjustEndPosition(float f, float f2) {
        this.mIsAdjustEndPos = true;
        int offsetForPosition = getOffsetForPosition(f, f2);
        if (offsetForPosition == this.mSelectStart) {
            if (offsetForPosition == this.mTextLayout.getText().length() || (f < this.mSelectStartPos.x && offsetForPosition > 0)) {
                offsetForPosition--;
            } else {
                offsetForPosition++;
            }
        }
        updateSelectionRange(this.mSelectStart, offsetForPosition);
    }

    private void adjustStartPosition(float f, float f2) {
        this.mIsAdjustStartPos = true;
        int offsetForPosition = getOffsetForPosition(f, f2);
        if (this.mSelectEnd == offsetForPosition) {
            if (offsetForPosition == this.mTextLayout.getText().length() || (f < this.mSelectEndPos.x && offsetForPosition > 0)) {
                offsetForPosition--;
            } else {
                offsetForPosition++;
            }
        }
        updateSelectionRange(offsetForPosition, this.mSelectEnd);
    }

    public static boolean com_lynx_tasm_behavior_ui_text_AndroidText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AndroidText androidText, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(androidText.com_lynx_tasm_behavior_ui_text_AndroidText__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, androidText);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private PointF getBottomPositionForOffset(int i, boolean z) {
        float primaryHorizontal = this.mTextLayout.getPrimaryHorizontal(i);
        int lineForOffset = this.mTextLayout.getLineForOffset(i);
        float lineBottom = this.mTextLayout.getLineBottom(lineForOffset);
        if (i == this.mTextLayout.getLineStart(lineForOffset) && lineForOffset > 0 && !z) {
            primaryHorizontal = this.mTextLayout.getWidth();
            lineBottom = this.mTextLayout.getLineBottom(lineForOffset - 1);
        }
        return new PointF(primaryHorizontal, lineBottom);
    }

    private int getOffsetAtCoordinate(int i, float f) {
        int offsetForHorizontal = this.mTextLayout.getOffsetForHorizontal(i, Math.min(getWidth() - 1, Math.max(0.0f, f)));
        if (f > this.mTextLayout.getSecondaryHorizontal(offsetForHorizontal) + ((this.mTextLayout.getLineRight(i) - r1) / 2.0d)) {
            return this.mTextLayout.getLineEnd(i);
        }
        return offsetForHorizontal;
    }

    private void performEndSelection(float f, float f2) {
        requestDisallowInterceptTouchEvent(false);
        if (!this.mIsInSelection) {
            removeCheckLongPressCallback();
            return;
        }
        boolean z = this.mIsAdjustEndPos;
        if (!z && !this.mIsAdjustStartPos) {
            clearSelection();
            return;
        }
        if (this.mIsAdjustStartPos) {
            adjustStartPosition(f, f2);
            updateSelectStartEnd();
        } else if (z) {
            adjustEndPosition(f, f2);
            updateSelectStartEnd();
        }
        showToolbar();
        this.mIsAdjustStartPos = false;
        this.mIsAdjustEndPos = false;
    }

    private void performMovingSelection(float f, float f2) {
        CheckForLongPress checkForLongPress = this.mCheckForLongPress;
        if (checkForLongPress != null && (Math.abs(f - checkForLongPress.mX) > 1.0f || Math.abs(f2 - this.mCheckForLongPress.mY) > 1.0f)) {
            removeCheckLongPressCallback();
        }
        if (this.mIsAdjustStartPos) {
            adjustStartPosition(f, f2);
        } else {
            if (!this.mIsAdjustEndPos) {
                return;
            }
            adjustEndPosition(f, f2);
        }
    }

    private void performBeginSelection(float f, float f2) {
        hideToolbar();
        if (this.mIsInSelection) {
            this.mShouldResponseMove = true;
            if (distanceBetweenPoints(this.mStartHandlerPos, f, f2) < 50.0d) {
                adjustStartPosition(f, f2);
                requestDisallowInterceptTouchEvent(true);
            } else if (distanceBetweenPoints(this.mEndHandlerPos, f, f2) < 50.0d) {
                adjustEndPosition(f, f2);
                requestDisallowInterceptTouchEvent(true);
            } else {
                this.mShouldResponseMove = false;
            }
        }
        if (!this.mIsAdjustEndPos && !this.mIsAdjustStartPos) {
            removeCheckLongPressCallback();
            CheckForLongPress checkForLongPress = new CheckForLongPress(f, f2);
            this.mCheckForLongPress = checkForLongPress;
            TimonTransmit.android_view_View_postDelayed(this, checkForLongPress, ViewConfiguration.getLongPressTimeout());
        }
    }

    private void updateSelectionRange(int i, int i2) {
        boolean z;
        int i3;
        if (this.mSelectionLeftCursor == null) {
            initSelectionCursor(getContext());
        }
        updateSelectionStyle();
        int i4 = this.mLastSelectStart;
        if (i4 != -1 ? i4 < i || this.mLastSelectEnd < i2 : i2 > i) {
            z = true;
        } else {
            z = false;
        }
        this.mIsForward = z;
        this.mLastSelectStart = this.mSelectStart;
        this.mLastSelectEnd = this.mSelectEnd;
        this.mSelectStart = i;
        this.mSelectEnd = i2;
        if (i >= 0 && i <= this.mTextLayout.getText().length() && (i3 = this.mSelectEnd) >= 0 && i3 <= this.mTextLayout.getText().length()) {
            Selection.setSelection((Spannable) this.mTextLayout.getText(), Math.min(this.mSelectStart, this.mSelectEnd), Math.max(this.mSelectStart, this.mSelectEnd));
            this.mSelectStartPos.set(getBottomPositionForOffset(Math.min(this.mSelectStart, this.mSelectEnd), true));
            this.mSelectEndPos.set(getBottomPositionForOffset(Math.max(this.mSelectStart, this.mSelectEnd), false));
            this.mStartHandlerPos.set(this.mSelectStartPos.x - (this.mSelectionLeftCursor.getBounds().width() / 2.0f), this.mSelectStartPos.y + (this.mSelectionLeftCursor.getBounds().height() / 2.0f));
            this.mEndHandlerPos.set(this.mSelectEndPos.x + (this.mSelectionRightCursor.getBounds().width() / 2.0f), this.mSelectEndPos.y + (this.mSelectionRightCursor.getBounds().height() / 2.0f));
            clearOtherSelection();
            return;
        }
        Selection.removeSelection((Spannable) this.mTextLayout.getText());
    }

    public ArrayList<RectF> getTextBoundingBoxes(int i, int i2) {
        ArrayList<RectF> arrayList = new ArrayList<>();
        Layout layout = this.mTextLayout;
        if (layout != null && layout.getText().length() >= i2 && i <= i2 && i >= 0) {
            if (i == i2) {
                int lineForOffset = this.mTextLayout.getLineForOffset(i);
                arrayList.add(new RectF(0.0f, 0.0f, 0.0f, this.mTextLayout.getLineBottom(lineForOffset) - this.mTextLayout.getLineTop(lineForOffset)));
            } else {
                int lineForOffset2 = this.mTextLayout.getLineForOffset(i);
                int lineForOffset3 = this.mTextLayout.getLineForOffset(i2);
                for (int i3 = lineForOffset2; i3 <= lineForOffset3; i3++) {
                    Rect rect = new Rect();
                    this.mTextLayout.getLineBounds(i3, rect);
                    if (i3 == lineForOffset2 || i3 == lineForOffset3) {
                        rect.left = (int) Math.max(rect.left, this.mTextLayout.getSecondaryHorizontal(i));
                        rect.right = (int) Math.min(rect.right, this.mTextLayout.getSecondaryHorizontal(i2));
                    }
                    float f = rect.left;
                    PointF pointF = this.mTextTranslateOffset;
                    float f2 = pointF.x;
                    rect.left = (int) (f - f2);
                    rect.right = (int) (rect.right - f2);
                    float f3 = rect.top;
                    float f4 = pointF.y;
                    rect.top = (int) (f3 - f4);
                    rect.bottom = (int) (rect.bottom - f4);
                    arrayList.add(new RectF(rect));
                }
            }
        }
        return arrayList;
    }

    private double distanceBetweenPoints(PointF pointF, float f, float f2) {
        return Math.sqrt(Math.pow(pointF.x - f, 2.0d) + Math.pow(pointF.y - f2, 2.0d));
    }

    public ArrayList<RectF> setTextSelection(float f, float f2, float f3, float f4, boolean z, boolean z2) {
        invalidate();
        if (f >= 0.0f && f2 >= 0.0f && f3 >= 0.0f && f4 >= 0.0f) {
            int offsetForPosition = getOffsetForPosition(f, f2);
            int offsetForPosition2 = getOffsetForPosition(f3, f4);
            if (offsetForPosition >= 0 && offsetForPosition2 >= 0) {
                if (offsetForPosition == offsetForPosition2) {
                    PointF centerPositionForOffset = getCenterPositionForOffset(offsetForPosition);
                    if (offsetForPosition == this.mTextLayout.getText().length() || (offsetForPosition > 0 && f < centerPositionForOffset.x)) {
                        offsetForPosition--;
                    } else {
                        offsetForPosition2++;
                    }
                }
                this.mIsShowStartHandle = z;
                this.mIsShowEndHandle = z2;
                this.mIsInSelection = true;
                updateSelectionRange(offsetForPosition, offsetForPosition2);
                updateSelectStartEnd();
                return getTextBoundingBoxes(this.mSelectStart, this.mSelectEnd);
            }
            clearSelection();
            return new ArrayList<>();
        }
        clearSelection();
        return new ArrayList<>();
    }
}
