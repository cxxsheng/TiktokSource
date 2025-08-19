package com.bytedance.xelement.markdown;

import X.C2292761Ehz;
import X.C2292791Ei2;
import X.C2292821Ei5;
import X.C2292861Ei9;
import X.C2292901EiD;
import Y.ARunnableS180S0200000_49;
import Y.ARunnableS385S0100000_49;
import Y.ARunnableS48S0101000_49;
import Y.ARunnableS97S0300000_49;
import android.content.Context;
import android.graphics.RectF;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.Assertions;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class MarkdownUI extends UIGroup<C2292761Ehz> {
    public C2292791Ei2 mBundle;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        C2292761Ehz c2292761Ehz = (C2292761Ehz) this.mView;
        float f = this.mPaddingLeft + this.mBorderLeftWidth;
        float f2 = this.mPaddingTop + this.mBorderTopWidth;
        c2292761Ehz.C = f;
        c2292761Ehz.D = f2;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChildrenExposureUI() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            LynxBaseUI childAt = getChildAt(childCount);
            if (childAt instanceof MarkdownLinkExposureUI) {
                MarkdownLinkExposureUI markdownLinkExposureUI = (MarkdownLinkExposureUI) childAt;
                this.mContext.removeUIFromExposedMap(markdownLinkExposureUI, markdownLinkExposureUI.a);
                removeChild(markdownLinkExposureUI);
            }
        }
    }

    public MarkdownUI(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(defaultBoolean = false, name = "text-selection")
    public void setEnableTextSelection(boolean z) {
        ((C2292761Ehz) this.mView).setEnableTextSelection(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2292761Ehz createView(Context context) {
        Markdown.ensureInitialized();
        return new C2292761Ehz(context);
    }

    @LynxProp(defaultInt = 0, name = "selection-background-color")
    public void setSelectionBackgroundColor(int i) {
        C2292761Ehz c2292761Ehz = (C2292761Ehz) this.mView;
        c2292761Ehz.getClass();
        if (i == 0) {
            i = C2292761Ehz.f4839J;
        }
        c2292761Ehz.h = i;
    }

    @LynxProp(defaultInt = 0, name = "selection-handle-color")
    public void setSelectionHandleColor(int i) {
        C2292761Ehz c2292761Ehz = (C2292761Ehz) this.mView;
        c2292761Ehz.getClass();
        if (i == 0) {
            i = C2292761Ehz.K;
        }
        c2292761Ehz.i = i;
    }

    @LynxProp(defaultInt = 0, name = "selection-handle-size")
    public void setSelectionHandleSize(int i) {
        C2292761Ehz c2292761Ehz = (C2292761Ehz) this.mView;
        if (i <= 0) {
            i = c2292761Ehz.k;
        }
        c2292761Ehz.j = i;
    }

    @LynxProp(name = "markdown-effect")
    public void setMarkdownEffect(ReadableMap readableMap) {
        String string;
        C2292761Ehz c2292761Ehz = (C2292761Ehz) this.mView;
        C2292821Ei5 c2292821Ei5 = null;
        if (readableMap != null && (string = readableMap.getString("type", null)) != null && string.equals("text-mask")) {
            c2292821Ei5 = new C2292821Ei5(readableMap);
        }
        c2292761Ehz.setEffect(c2292821Ei5);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        boolean z = obj instanceof C2292791Ei2;
        if (z) {
            this.mBundle = (C2292791Ei2) obj;
        }
        C2292761Ehz c2292761Ehz = (C2292761Ehz) this.mView;
        c2292761Ehz.getClass();
        if (z) {
            UIThreadUtils.runOnUiThreadImmediately(new ARunnableS97S0300000_49(c2292761Ehz, this, obj, 2));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        super.insertChild(lynxBaseUI, i);
        if (lynxBaseUI instanceof LynxUI) {
            ((LynxUI) lynxBaseUI).setVisibilityForView(4);
        }
    }

    public static /* synthetic */ void lambda$null$0(Callback callback, JavaOnlyMap javaOnlyMap) {
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void clearStatus(ReadableMap readableMap, Callback callback) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) getLynxContext().findShadowNodeBySign(getSign());
        if (markdownShadowNode == null) {
            callback.invoke(1, "shadow node destroyed");
        } else {
            markdownShadowNode.LIZ(new ARunnableS385S0100000_49(markdownShadowNode, 20));
        }
    }

    @LynxUIMethod
    public void getSelectedText(ReadableMap readableMap, Callback callback) {
        T t2 = this.mView;
        if (t2 != 0) {
            String selectedText = ((C2292761Ehz) t2).getSelectedText();
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("selectedText", selectedText);
            callback.invoke(0, javaOnlyMap);
            return;
        }
        callback.invoke(6);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellPrepareForReuse(String str, LynxBaseUI lynxBaseUI) {
        super.onListCellPrepareForReuse(str, lynxBaseUI);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
        if (shadowNodeFindShadowNodeBySign instanceof MarkdownShadowNode) {
            MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) shadowNodeFindShadowNodeBySign;
            markdownShadowNode.getClass();
            markdownShadowNode.LIZ(new ARunnableS385S0100000_49(markdownShadowNode, 18));
        }
    }

    private JavaOnlyMap getHandleMap(ArrayList<Float> arrayList, RectF rectF) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        float f = getLynxContext().getScreenMetrics().density;
        javaOnlyMap.putDouble("x", (((rectF.left + getPaddingLeft()) + getBorderLeftWidth()) + arrayList.get(0).floatValue()) / f);
        javaOnlyMap.putDouble("y", (((rectF.top + getPaddingTop()) + getBorderTopWidth()) + arrayList.get(1).floatValue()) / f);
        javaOnlyMap.putDouble("radius", arrayList.get(2).floatValue() / f);
        return javaOnlyMap;
    }

    @LynxUIMethod
    public void getContent(ReadableMap readableMap, Callback callback) {
        MarkdownDocument markdownDocument;
        int i = readableMap.getInt("start", 0);
        int i2 = readableMap.getInt("end", UserPublishActiveness.INVALID_VALUE);
        C2292791Ei2 c2292791Ei2 = this.mBundle;
        if (c2292791Ei2 != null && (markdownDocument = c2292791Ei2.LIZ) != null) {
            if (i >= i2) {
                callback.invoke(4, "start >= end");
                return;
            }
            String contentByCharRange = markdownDocument.getContentByCharRange(i, i2);
            if (contentByCharRange == null) {
                callback.invoke(4);
                return;
            }
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put(MiPushMessage.KEY_CONTENT, contentByCharRange);
            callback.invoke(0, javaOnlyMap);
            return;
        }
        callback.invoke(6, "can't get content when parsing");
    }

    @LynxUIMethod
    public void getImages(ReadableMap readableMap, Callback callback) {
        C2292791Ei2 c2292791Ei2 = this.mBundle;
        if (c2292791Ei2 == null) {
            callback.invoke(1, "parse not finished");
            return;
        }
        String[] images = c2292791Ei2.LIZ.getImages();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (String str : images) {
            javaOnlyArray.pushString(str);
        }
        javaOnlyMap.put("images", javaOnlyArray);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void getParseResult(ReadableMap readableMap, Callback callback) {
        ReadableArray array = readableMap.getArray("tags", null);
        if (array != null && array.size() != 0) {
            MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) getLynxContext().findShadowNodeBySign(getSign());
            if (markdownShadowNode == null) {
                callback.invoke(1, "can't find markdown shadow node");
                return;
            } else {
                markdownShadowNode.LIZ(new ARunnableS97S0300000_49(markdownShadowNode, array, callback, 1));
                return;
            }
        }
        callback.invoke(4, "param invalid: no tags");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellAppear(String str, LynxBaseUI lynxBaseUI) {
        super.onListCellAppear(str, lynxBaseUI);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
        if (shadowNodeFindShadowNodeBySign instanceof MarkdownShadowNode) {
            Object valueFromNativeStorage = lynxBaseUI.getValueFromNativeStorage(constructListStateCacheKey(getTagName(), str, getIdSelector()));
            if (valueFromNativeStorage != null && (valueFromNativeStorage instanceof C2292861Ei9)) {
                MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) shadowNodeFindShadowNodeBySign;
                markdownShadowNode.getClass();
                markdownShadowNode.LIZ(new ARunnableS180S0200000_49(markdownShadowNode, (C2292861Ei9) valueFromNativeStorage, 10));
            } else {
                MarkdownShadowNode markdownShadowNode2 = (MarkdownShadowNode) shadowNodeFindShadowNodeBySign;
                markdownShadowNode2.getClass();
                markdownShadowNode2.LIZ(new ARunnableS385S0100000_49(markdownShadowNode2, 18));
            }
        }
    }

    @LynxUIMethod
    public void pauseAnimation(ReadableMap readableMap, Callback callback) {
        int i;
        C2292791Ei2 c2292791Ei2 = this.mBundle;
        if (c2292791Ei2 == null) {
            callback.invoke(1, "animation not start");
            return;
        }
        MarkdownShadowNode markdownShadowNode = c2292791Ei2.LJ.get();
        if (markdownShadowNode == null) {
            callback.invoke(1, "shadow node destroyed");
            return;
        }
        synchronized (markdownShadowNode) {
            markdownShadowNode.r = true;
            i = markdownShadowNode.o;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("animationStep", Integer.valueOf(i));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void resumeAnimation(ReadableMap readableMap, Callback callback) {
        C2292791Ei2 c2292791Ei2 = this.mBundle;
        if (c2292791Ei2 == null) {
            callback.invoke(1, "animation not start");
            return;
        }
        MarkdownShadowNode markdownShadowNode = c2292791Ei2.LJ.get();
        if (markdownShadowNode == null) {
            callback.invoke(1, "shadow node destroyed");
        } else {
            markdownShadowNode.LIZ(new ARunnableS48S0101000_49(markdownShadowNode, readableMap.getInt("animationStep", -1), 1));
            callback.invoke(0);
        }
    }

    private JavaOnlyMap getMapFromRect(RectF rectF, RectF rectF2) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        float f = getLynxContext().getScreenMetrics().density;
        javaOnlyMap.putDouble("left", (((rectF.left + getPaddingLeft()) + getBorderLeftWidth()) + rectF2.left) / f);
        javaOnlyMap.putDouble("top", (((rectF.top + getPaddingTop()) + getBorderTopWidth()) + rectF2.top) / f);
        javaOnlyMap.putDouble("right", (((rectF.left + getPaddingLeft()) + getBorderLeftWidth()) + rectF2.right) / f);
        javaOnlyMap.putDouble("bottom", (((rectF.top + getPaddingTop()) + getBorderTopWidth()) + rectF2.bottom) / f);
        javaOnlyMap.putDouble("width", rectF2.width() / f);
        javaOnlyMap.putDouble("height", rectF2.height() / f);
        return javaOnlyMap;
    }

    @LynxUIMethod
    public void getTextBoundingRect(ReadableMap readableMap, Callback callback) {
        C2292791Ei2 c2292791Ei2;
        ArrayList<RectF> arrayList;
        try {
            int i = readableMap.getInt("start");
            int i2 = readableMap.getInt("end");
            if (i <= i2 && i >= 0 && i2 >= 0) {
                T t2 = this.mView;
                if (t2 != 0 && (c2292791Ei2 = this.mBundle) != null && c2292791Ei2.LIZ != null) {
                    C2292761Ehz c2292761Ehz = (C2292761Ehz) t2;
                    if (i <= i2) {
                        arrayList = c2292761Ehz.a.LIZ.getSelectionRectByCharPos(i, i2);
                    } else {
                        arrayList = new ArrayList<>();
                    }
                    if (arrayList.size() > 0) {
                        callback.invoke(0, getTextBoundingRectFromBoxes(arrayList, readableMap, LynxUIHelper.getRelativePositionInfo(this, readableMap)));
                        return;
                    }
                }
                callback.invoke(1, "Can not find text bounding rect.");
                return;
            }
            callback.invoke(4, "parameter is invalid");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.xe.mar4.MarkdownUI", "getTextBoundingRect", "java/lang/Exception", ProfileManager.VERSION);
            callback.invoke(1, e.getMessage());
        }
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x011b: INVOKE (r13 I:com.lynx.react.bridge.Callback), (r2 I:java.lang.Object[]) INTERFACE call: com.lynx.react.bridge.Callback.invoke(java.lang.Object[]):void A[MD:(java.lang.Object[]):void VARARG (m)] (LINE:34013467), block:B:30:0x0101 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    @com.lynx.tasm.behavior.LynxUIMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextSelection(com.lynx.react.bridge.ReadableMap r23, com.lynx.react.bridge.Callback r24) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.xelement.markdown.MarkdownUI.setTextSelection(com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
    }

    private JavaOnlyMap getTextBoundingRectFromBoxes(ArrayList<RectF> arrayList, ReadableMap readableMap, RectF rectF) {
        RectF rectF2 = new RectF(arrayList.get(0));
        for (int i = 1; i < arrayList.size(); i++) {
            rectF2.union(arrayList.get(i));
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putMap("boundingRect", getMapFromRect(rectF, rectF2));
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            javaOnlyArray.add(getMapFromRect(rectF, arrayList.get(i2)));
        }
        javaOnlyMap.putArray("boxes", javaOnlyArray);
        return javaOnlyMap;
    }

    public static void lambda$getParseResult$1(MarkdownShadowNode markdownShadowNode, ReadableArray readableArray, Callback callback) {
        MarkdownDocument markdownDocument;
        ArrayList<C2292901EiD> syntaxRanges;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("id", markdownShadowNode.b);
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        for (int i = 0; i < readableArray.size(); i++) {
            String string = readableArray.getString(i);
            if (string != null && (markdownDocument = markdownShadowNode.h) != null && (syntaxRanges = markdownDocument.getSyntaxRanges(string)) != null && syntaxRanges.size() != 0) {
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                Iterator<C2292901EiD> it = syntaxRanges.iterator();
                while (it.hasNext()) {
                    C2292901EiD next = it.next();
                    JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
                    javaOnlyMap3.put("start", Integer.valueOf(next.LIZ));
                    javaOnlyMap3.put("end", Integer.valueOf(next.LIZIZ));
                    javaOnlyArray.pushMap(javaOnlyMap3);
                }
                javaOnlyMap2.put(string, javaOnlyArray);
            }
        }
        javaOnlyMap.put("result", javaOnlyMap2);
        UIThreadUtils.runOnUiThreadImmediately(new ARunnableS180S0200000_49(callback, javaOnlyMap, 9));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellDisAppear(String str, LynxBaseUI lynxBaseUI, boolean z) {
        super.onListCellDisAppear(str, lynxBaseUI, z);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Assertions.assertCondition(z);
        String strConstructListStateCacheKey = constructListStateCacheKey(getTagName(), str, getIdSelector());
        if (z) {
            ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
            if (shadowNodeFindShadowNodeBySign instanceof MarkdownShadowNode) {
                MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) shadowNodeFindShadowNodeBySign;
                markdownShadowNode.getClass();
                C2292861Ei9 c2292861Ei9 = new C2292861Ei9();
                c2292861Ei9.LIZ = markdownShadowNode.o;
                c2292861Ei9.LIZIZ = markdownShadowNode.r;
                c2292861Ei9.LIZJ = markdownShadowNode.I;
                c2292861Ei9.LIZLLL = markdownShadowNode.f8148J;
                lynxBaseUI.storeKeyToNativeStorage(strConstructListStateCacheKey, c2292861Ei9);
                return;
            }
            return;
        }
        lynxBaseUI.removeKeyFromNativeStorage(strConstructListStateCacheKey);
    }
}
