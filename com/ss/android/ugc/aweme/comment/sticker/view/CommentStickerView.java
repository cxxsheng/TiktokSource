package com.ss.android.ugc.aweme.comment.sticker.view;

import X.AbstractC740430SuM;
import X.C04AB;
import X.C0SWV;
import X.C0TMS;
import X.C0XNL;
import X.C1FJY;
import X.C2227308hI;
import X.C2268221DjV;
import X.C2308881FJb;
import X.C742990SyU;
import X.HandlerC285110Azi;
import X.InterfaceC2308961FJj;
import X.InterfaceC2308971FJk;
import X.InterfaceC699510RPe;
import X.InterfaceC726530SVc;
import X.InterfaceC726910SWo;
import X.InterfaceC742960SyR;
import X.InterfaceC743140Syj;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class CommentStickerView extends LinearLayout implements C0SWV<C2308881FJb>, InterfaceC726910SWo, InterfaceC742960SyR {
    public View a;
    public InterfaceC2308961FJj b;
    public CommentVideoModel c;
    public boolean d;
    public final Lazy e;
    public InterfaceC743140Syj f;
    public final int g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9007m;

    public void setController(InterfaceC2308971FJk controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    public void setPlayPosition(long j) {
    }

    @Override // X.InterfaceC742960SyR
    public final boolean LIZ() {
        return this.f9007m;
    }

    public int getMReplyTextId() {
        return this.g;
    }

    public CommentVideoModel getModel() {
        return this.c;
    }

    public InterfaceC743140Syj getViewListener() {
        return this.f;
    }

    public final CommentVideoModel getData() {
        return getModel();
    }

    private final SmartCircleImageView getAvatarView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartCircleImageView) value;
    }

    private final SimpleDraweeView getCommentEmojiView() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    private final LinearLayout getTextLayout() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public void LJIIIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1FJU
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getRoot().getWidth() > 0 && this.a.getCommentTextView().getLineCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    this.a.LJIIJJI();
                }
            }
        });
    }

    public DmtTextView getCommentTextView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    @Override // android.view.View
    public final HandlerC285110Azi getHandler() {
        return (HandlerC285110Azi) this.e.getValue();
    }

    public final DmtTextView getReplyTextView() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public View getRoot() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override // X.C0SWV
    public final int LJFF() {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    public void LJIIJJI() {
        int width = getTextLayout().getWidth();
        int width2 = getRoot().getWidth() - getTextLayout().getWidth();
        if (getCommentTextView().getWidth() < width && getReplyTextView().getWidth() < width && !this.d) {
            getLayoutParams().width = width2 + Math.max(getCommentTextView().getWidth(), getReplyTextView().getWidth());
            this.d = true;
            requestLayout();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1FJT
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    this.a.setVisibility(0);
                    InterfaceC743140Syj viewListener = this.a.getViewListener();
                    if (viewListener != null) {
                        viewListener.LIZ();
                    }
                }
            });
            return;
        }
        if (getCommentTextView().getLineCount() <= 4) {
            LJI(new C1FJY() { // from class: X.1FJc
            });
        } else if (getCommentTextView().getLineCount() <= 6) {
            LJI(new C1FJY() { // from class: X.1FJd
            });
        } else {
            LJI(new C1FJY() { // from class: X.1FJe
            });
        }
        getCommentTextView().setMaxLines(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1FJT
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                this.a.setVisibility(0);
                InterfaceC743140Syj viewListener = this.a.getViewListener();
                if (viewListener != null) {
                    viewListener.LIZ();
                }
            }
        });
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        CommentVideoModel commentVideoModel;
        InteractStickerStruct interactStickerStruct;
        InteractStickerStruct interactStickerStructLLD;
        if (getModel() == null) {
            setModel(new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null));
        }
        CommentVideoModel model = getModel();
        if (model == null) {
            commentVideoModel = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null);
        } else {
            commentVideoModel = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, model.getType(), model.getTitle(), model.getCoverImage(), model.getAwemeType(), model.getPublishInCommentPanel(), "", "", 0, null, null, null, -1, 0, null);
            commentVideoModel.setStartTime(model.getStartTime());
            commentVideoModel.setEndTime(model.getEndTime());
        }
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null && (interactStickerStructLLD = interfaceC2308961FJj.LLD()) != null) {
            interactStickerStruct = new InteractStickerStruct();
            interactStickerStruct.setType(interactStickerStructLLD.getType());
            interactStickerStruct.setIndex(interactStickerStructLLD.getIndex());
            interactStickerStruct.setAttr(interactStickerStructLLD.getAttr());
            interactStickerStruct.setTrackList(interactStickerStructLLD.getTrackList());
        } else {
            interactStickerStruct = new InteractStickerStruct();
        }
        return new C2308881FJb(commentVideoModel, interactStickerStruct);
    }

    public void setModel(CommentVideoModel commentVideoModel) {
        this.c = commentVideoModel;
    }

    public void setViewListener(InterfaceC743140Syj interfaceC743140Syj) {
        this.f = interfaceC743140Syj;
    }

    public void setDumpData(InterfaceC2308961FJj dumpData) {
        Intrinsics.checkNotNullParameter(dumpData, "dumpData");
        this.b = dumpData;
    }

    public void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.a = view;
    }

    @Override // X.C0SX1
    public void setAlpha(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3137255f;
        }
        LJ(f, false);
    }

    @Override // X.InterfaceC726910SWo
    public void setEndTime(int i) {
        CommentVideoModel data = getData();
        if (data != null) {
            data.setEndTime(i);
        }
    }

    @Override // X.InterfaceC726910SWo
    public void setStartTime(int i) {
        CommentVideoModel data = getData();
        if (data != null) {
            data.setStartTime(i);
        }
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    public final void setAvatarImage(UrlModel urlModel) {
        if (urlModel == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.into(getAvatarView());
        lightenImageRequestBuilderLoad.display();
    }

    @Override // X.InterfaceC742960SyR
    public void setTouching(boolean z) {
        if (z == this.f9007m) {
            return;
        }
        this.f9007m = z;
        if (!z) {
            SystemClock.elapsedRealtime();
            getHandler().postDelayed(new Runnable() { // from class: X.1FJf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            }, 1000L);
        }
    }

    public void LJIIJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d370c, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRoot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        setBackgroundResource(R.drawable.__res_0x7f081098);
        setOrientation(0);
        setVisibility(8);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.st.v.CommentStickerView", "com_ss_android_ugc_aweme_comment_sticker_view_CommentStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAuthorName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() > 10) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            str = StringBuilderCache.release(sb);
        }
        getReplyTextView().setText(getContext().getResources().getString(getMReplyTextId(), str));
    }

    public void setCommentMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getCommentTextView().setText(str);
        setImportantForAccessibility(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getResources().getString(R.string.__res_0x7f110128));
        sb.append(str);
        setContentDescription(StringBuilderCache.release(sb));
        InterfaceC699510RPe uiService = C2268221DjV.LIZ().getUiService();
        DmtTextView commentTextView = getCommentTextView();
        uiService.getClass();
        EmojiViewHelper.checkEmoji(commentTextView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStickerView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 219));
        this.g = R.string.__res_0x7f1175f9;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 142));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 144));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 145));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 146));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 143));
        LJIIJ(context);
    }

    public final void LJI(C1FJY c1fjy) {
        int i;
        Pair pair;
        int fontMetricsInt;
        getReplyTextView().setTextSize(0, C04AB.LIZ(getContext(), c1fjy.LIZ));
        getCommentTextView().setTextSize(0, C04AB.LIZ(getContext(), c1fjy.LIZIZ));
        DmtTextView commentTextView = getCommentTextView();
        int iLIZ = (int) C04AB.LIZ(getContext(), c1fjy.LIZJ);
        Emoji emoji = null;
        if (commentTextView != null && commentTextView.getPaint() != null && iLIZ != (fontMetricsInt = commentTextView.getPaint().getFontMetricsInt(null))) {
            commentTextView.setLineSpacing(iLIZ - fontMetricsInt, 1.0f);
        }
        CommentVideoModel model = getModel();
        if (model != null && model.getEmoji() != null) {
            ViewGroup.LayoutParams layoutParams = getCommentEmojiView().getLayoutParams();
            CommentVideoModel model2 = getModel();
            if (model2 != null) {
                emoji = model2.getEmoji();
            }
            Intrinsics.checkNotNull(emoji);
            float fLIZ = C04AB.LIZ(getContext(), c1fjy.LIZLLL);
            UrlModel animateUrl = emoji.getAnimateUrl();
            if (animateUrl == null) {
                pair = new Pair(0, 0);
            } else {
                int width = emoji.getWidth();
                int height = emoji.getHeight();
                if (width == 0 || height == 0) {
                    Integer width2 = animateUrl.getWidth();
                    Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                    width = width2.intValue();
                    Integer height2 = animateUrl.getHeight();
                    Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                    height = height2.intValue();
                }
                int i2 = (int) fLIZ;
                if (width > 0 && height > 0) {
                    i = (int) ((width * fLIZ) / height);
                } else {
                    i = i2;
                }
                pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (iIntValue == 0 || iIntValue2 == 0) {
                getCommentEmojiView().setVisibility(8);
            }
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
            }
        }
    }

    @Override // X.InterfaceC726910SWo
    public final void LJ(float f, boolean z) {
        setAlpha(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStickerView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 219));
        this.g = R.string.__res_0x7f1175f9;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 142));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 144));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 145));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 146));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 143));
        LJIIJ(context);
    }

    public void LIZLLL(CommentVideoModel commentVideoModel, C742990SyU c742990SyU) {
        UrlModel userAvatar;
        String commentMsg;
        Emoji emoji;
        setVisibility(4);
        setModel(commentVideoModel);
        setViewListener(c742990SyU);
        CommentVideoModel model = getModel();
        String userName = null;
        if (model != null) {
            userAvatar = model.getUserAvatar();
        } else {
            userAvatar = null;
        }
        setAvatarImage(userAvatar);
        CommentVideoModel model2 = getModel();
        if (model2 != null) {
            commentMsg = model2.getCommentMsg();
        } else {
            commentMsg = null;
        }
        setCommentMsg(commentMsg);
        CommentVideoModel model3 = getModel();
        if (model3 != null) {
            emoji = model3.getEmoji();
        } else {
            emoji = null;
        }
        LJIIL(emoji, false);
        CommentVideoModel model4 = getModel();
        if (model4 != null) {
            userName = model4.getUserName();
        }
        setAuthorName(userName);
        LJIIIZ();
    }

    public final void LJIIL(Emoji emoji, boolean z) {
        String str;
        if (emoji != null && emoji.getAnimateUrl() != null) {
            UrlModel animateUrl = emoji.getAnimateUrl();
            Intrinsics.checkNotNull(animateUrl);
            List<String> urlList = animateUrl.getUrlList();
            if (urlList != null && !urlList.isEmpty()) {
                getCommentEmojiView().setVisibility(0);
                UrlModel animateUrl2 = emoji.getAnimateUrl();
                Intrinsics.checkNotNull(animateUrl2);
                List<String> urlList2 = animateUrl2.getUrlList();
                if (urlList2 != null) {
                    str = urlList2.get(0);
                } else {
                    str = null;
                }
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
                imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                imageDecodeOptionsBuilder.setForceStaticImage(true);
                ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getCommentEmojiView().getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(z);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
                getCommentEmojiView().setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                return;
            }
        }
        getCommentEmojiView().setVisibility(8);
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        InteractStickerStruct interactStickerStructLLD;
        int endTime;
        int startTime;
        C2308881FJb stickerData = (C2308881FJb) interfaceC726530SVc;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        CommentVideoModel model = getModel();
        if (model != null) {
            CommentVideoModel commentVideoModel = stickerData.a;
            if (commentVideoModel != null) {
                startTime = commentVideoModel.getStartTime();
            } else {
                startTime = 0;
            }
            model.setStartTime(startTime);
        }
        CommentVideoModel model2 = getModel();
        if (model2 != null) {
            CommentVideoModel commentVideoModel2 = stickerData.a;
            if (commentVideoModel2 != null) {
                endTime = commentVideoModel2.getEndTime();
            } else {
                endTime = 0;
            }
            model2.setEndTime(endTime);
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(stickerData.b);
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null) {
            interactStickerStructLLD = interfaceC2308961FJj.LLD();
        } else {
            interactStickerStructLLD = null;
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ2 = C0TMS.LJ(interactStickerStructLLD);
        if (normalTrackTimeStampLJ != null && normalTrackTimeStampLJ2 != null) {
            normalTrackTimeStampLJ.setRotation(normalTrackTimeStampLJ.getRotation() - normalTrackTimeStampLJ2.getRotation());
            if (!Intrinsics.areEqual(normalTrackTimeStampLJ2.getScale(), 0.0f)) {
                float fFloatValue = normalTrackTimeStampLJ.getScale().floatValue();
                Float scale = normalTrackTimeStampLJ2.getScale();
                Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                normalTrackTimeStampLJ.setScale(Float.valueOf(fFloatValue / scale.floatValue()));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(normalTrackTimeStampLJ);
            String json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList);
            InteractStickerStruct interactStickerStruct = stickerData.b;
            if (interactStickerStruct != null) {
                interactStickerStruct.setTrackList(json);
            }
            InterfaceC2308961FJj interfaceC2308961FJj2 = this.b;
            if (interfaceC2308961FJj2 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj2).LJIILL(false);
            }
            InterfaceC2308961FJj interfaceC2308961FJj3 = this.b;
            if (interfaceC2308961FJj3 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj3).LJIILJJIL(stickerData.b, Boolean.FALSE);
            }
            InterfaceC2308961FJj interfaceC2308961FJj4 = this.b;
            if (interfaceC2308961FJj4 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj4).LJIILL(true);
            }
        }
    }
}
