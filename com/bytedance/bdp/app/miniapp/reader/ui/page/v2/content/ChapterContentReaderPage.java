package com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content;

import X.AbstractC2222311Bre;
import X.AbstractC2222411Bro;
import X.C0XNL;
import X.C1095904Ag;
import X.C2222461Brt;
import X.C2222471Bru;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2223141Bsz;
import X.InterfaceC2222531Bs0;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage;
import com.bytedance.bdp.app.miniapp.reader.ui.util.CommonAttachmentUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.ttreader.tthtmlparser.dyreader.Range;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS164S0400000_47;
import kotlin.jvm.internal.ALambdaS269S0300000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ChapterContentReaderPage extends AbstractC2222411Bro {
    public final boolean k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final List<GeneralElement> f7422m;
    public final boolean n;
    public final int o;
    public final int p;
    public boolean q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7423t;
    public Float u;
    public boolean v;
    public FrameLayout w;

    @Override // X.AbstractC2222311Bre
    public boolean LJIIIZ() {
        return true;
    }

    public boolean LJIJJLI(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC2222311Bre
    public String getViewType() {
        return MiPushMessage.KEY_CONTENT;
    }

    @Override // X.AbstractC2222411Bro, X.AbstractC2222311Bre, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return LJIL(this, motionEvent);
    }

    public final boolean LJJI() {
        return this.n;
    }

    public final FrameLayout getAttachmentContainer() {
        return this.w;
    }

    public final Rect getCapsuleRect() {
        return this.l;
    }

    public final View getChapterLockMaskView() {
        return this.r;
    }

    public final boolean getComposing() {
        return this.k;
    }

    public final boolean getEndingViewAdded() {
        return this.q;
    }

    public final Float getFreeWordsLineBottom() {
        return this.u;
    }

    public final boolean getFreeWordsLockViewAdded() {
        return this.v;
    }

    public final List<GeneralElement> getGeneralElementList() {
        return this.f7422m;
    }

    public final int getPaddingLeftAdjusted() {
        return this.p;
    }

    public final int getPaddingTopAdjusted() {
        return this.o;
    }

    public final boolean getShrinkHeightToFreeWordsLine() {
        return this.f7423t;
    }

    public final View getVolumeImageView() {
        return this.s;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJJI() {
        if (this.n && LJIIJ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2222411Bro
    public boolean LJIILL() {
        if (super.LJIILL() && !this.k) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJ() {
        if (this.n) {
            return true;
        }
        if (LJIILJJIL() && LJIILL() && !this.k) {
            return true;
        }
        return false;
    }

    public final void setAttachmentContainer(FrameLayout frameLayout) {
        this.w = frameLayout;
    }

    public final void setChapterLockMaskView(View view) {
        this.r = view;
    }

    public final void setEndingViewAdded(boolean z) {
        this.q = z;
    }

    public final void setFreeWordsLineBottom(Float f) {
        this.u = f;
    }

    public final void setFreeWordsLockViewAdded(boolean z) {
        this.v = z;
    }

    public final void setShrinkHeightToFreeWordsLine(boolean z) {
        this.f7423t = z;
    }

    public final void setVolumeImageView(View view) {
        this.s = view;
    }

    public final boolean LJJ(float f) {
        if (LJII()) {
            if (getLayoutConfig().LJJIZ - f > getLayoutConfig().LJJII) {
                return true;
            }
            return false;
        }
        if (getLayoutConfig().LIZIZ - f > getLayoutConfig().LJJII) {
            return true;
        }
        return false;
    }

    private final int LJIJJ(boolean z) {
        Float f;
        if (LJII()) {
            if (z && this.u != null) {
                if (LJIILJJIL()) {
                    Float f2 = this.u;
                    Intrinsics.checkNotNull(f2);
                    if (LJJ(f2.floatValue())) {
                        this.v = true;
                    }
                    return (int) getLayoutConfig().LJJIZ;
                }
                this.f7423t = true;
                Float f3 = this.u;
                Intrinsics.checkNotNull(f3);
                return (int) f3.floatValue();
            }
            if (LJIIJ()) {
                return (int) getLayoutConfig().LJJIZ;
            }
            return (int) getComposedPage().LJIIIIZZ;
        }
        if (z && (f = this.u) != null) {
            Intrinsics.checkNotNull(f);
            if (LJJ(f.floatValue())) {
                this.v = true;
            }
        }
        return (int) getLayoutConfig().LIZIZ;
    }

    public static boolean LJIL(ChapterContentReaderPage chapterContentReaderPage, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(chapterContentReaderPage.LJIJJLI(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, chapterContentReaderPage);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.ChapterContentReaderPage", "com_bytedance_bdp_app_miniapp_reader_ui_page_v2_content_ChapterContentReaderPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2222311Bre
    public boolean LIZLLL(AbstractC2222311Bre abstractC2222311Bre, boolean z) {
        String contentId;
        AbstractC2222411Bro abstractC2222411Bro;
        C2222501Brx composedChapter;
        Chapter chapter;
        ChapterContentReaderPage chapterContentReaderPage;
        Object contentId2 = null;
        if (this.n && (((abstractC2222311Bre instanceof ChapterContentReaderPage) && (chapterContentReaderPage = (ChapterContentReaderPage) abstractC2222311Bre) != null && chapterContentReaderPage.n) || (abstractC2222311Bre instanceof LoadingReaderPage))) {
            return true;
        }
        if (z) {
            if (getComposedChapter().LIZ.LJ == Chapter.LockState.FREE_WORDS_LOCK) {
                if (abstractC2222311Bre != null) {
                    contentId2 = abstractC2222311Bre.getContentId();
                }
                if (!Intrinsics.areEqual(contentId2, getComposedChapter().LIZ.LIZ)) {
                    return true;
                }
            }
        } else {
            if (abstractC2222311Bre != null) {
                contentId = abstractC2222311Bre.getContentId();
            } else {
                contentId = null;
            }
            if (!Intrinsics.areEqual(contentId, getComposedChapter().LIZ.LIZ)) {
                if ((abstractC2222311Bre instanceof AbstractC2222411Bro) && (abstractC2222411Bro = (AbstractC2222411Bro) abstractC2222311Bre) != null && (composedChapter = abstractC2222411Bro.getComposedChapter()) != null && (chapter = composedChapter.LIZ) != null) {
                    contentId2 = chapter.LJ;
                }
                if (contentId2 == Chapter.LockState.FREE_WORDS_LOCK) {
                    return true;
                }
            }
        }
        if (abstractC2222311Bre != null) {
            return false;
        }
        return true;
    }

    public final void LJIJI(GeneralElement generalElement, View view, RectF rect, int i, int i2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(generalElement, "generalElement");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rect, "rect");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(RangesKt___RangesKt.coerceAtLeast((int) getLayoutConfig().LJJIL, 0), (int) rect.height(), 49);
        layoutParams.setMargins(0, this.o + ((int) rect.top), 0, 0);
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            frameLayout.addView(view, layoutParams);
        }
        if (C2222461Brt.LIZ[generalElement.getType().ordinal()] == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            int iWidth = rect2.width();
            int iHeight = rect2.height();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sensitive_word_detect", false);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.ChapterContentReaderPage", "addAttachment", "java/lang/Exception", ProfileManager.VERSION);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            if (iWidth > 0 && iHeight > 0) {
                getListener().LIZ(ReaderEventListener.ViewType.LynxCard, jCurrentTimeMillis, iWidth, iHeight, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterContentReaderPage(Context context, String contentId, final C2223141Bsz layoutConfig, final C2222501Brx composedChapter, C2222511Bry composedPage, boolean z, boolean z2, boolean z3, boolean z4, Rect rect, List<GeneralElement> generalElementList, final InterfaceC2222531Bs0 listener) {
        boolean z5;
        int i;
        float fFloatValue;
        Float f;
        float fDip2Px;
        float f2;
        Float f3;
        super(context, contentId, layoutConfig, composedChapter, composedPage, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        Intrinsics.checkNotNullParameter(generalElementList, "generalElementList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = z4;
        this.l = rect;
        this.f7422m = generalElementList;
        if (Intrinsics.areEqual(composedChapter.LIZ.LIZLLL.LIZIZ, "chapter") && CollectionsKt__CollectionsKt.listOf((Object[]) new Chapter.LockState[]{Chapter.LockState.LOCKED, Chapter.LockState.UNKNOWN}).contains(composedChapter.LIZ.LJ)) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.n = z5;
        if (z) {
            i = 0;
        } else {
            i = (int) layoutConfig.LJIIJ;
        }
        this.o = i;
        this.p = (int) layoutConfig.LJIILIIL;
        if (z3) {
            if (composedChapter.LIZ.LJIIJ < 0) {
                this.u = Float.valueOf(0.0f);
            } else {
                Iterator<Integer> it = RangesKt___RangesKt.until(0, composedPage.LIZLLL.rowCount).iterator();
                int i2 = -1;
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    Range lineRange = composedPage.LIZLLL.getLineRange(iNextInt);
                    Intrinsics.checkNotNullExpressionValue(lineRange, "composedPage.ttPage.getLineRange(it)");
                    IntRange intRangeLIZ = C2222471Bru.LIZ(lineRange);
                    int first = intRangeLIZ.getFirst();
                    int last = intRangeLIZ.getLast();
                    int i3 = composedChapter.LIZ.LJIIJ;
                    if (first <= i3 && i3 <= last) {
                        i2 = iNextInt;
                    }
                }
                if (i2 >= 0) {
                    RectF rectFRectForLineInPage = composedChapter.LIZJ.RectForLineInPage(i2, composedPage.LJ);
                    if (rectFRectForLineInPage != null) {
                        this.u = Float.valueOf(rectFRectForLineInPage.bottom);
                    }
                } else {
                    int i4 = composedPage.LIZLLL.rowCount;
                    if (i4 >= 2) {
                        RectF rectFRectForLineInPage2 = composedChapter.LIZJ.RectForLineInPage(i4 - 2, composedPage.LJ);
                        if (rectFRectForLineInPage2 != null) {
                            this.u = Float.valueOf(rectFRectForLineInPage2.bottom);
                        }
                    } else {
                        this.u = Float.valueOf(0.0f);
                    }
                }
            }
        }
        int iLJIJJ = LJIJJ(z3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterContentReaderPage, isVertical=");
        sb.append(z);
        sb.append(", finalPageHeight=");
        sb.append(iLJIJJ);
        BdpLogger.i("ReaderSize", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, iLJIJJ));
        if (this.f7423t && (f3 = this.u) != null) {
            Intrinsics.checkNotNull(f3);
            fFloatValue = f3.floatValue();
        } else {
            fFloatValue = composedPage.LJIIIIZZ;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) layoutConfig.LJJIL, (int) fFloatValue, 51);
        layoutParams.setMargins(this.p, this.o, 0, 0);
        addView(new C1095904Ag(context, new ALambdaS269S0300000_47(composedChapter, composedPage, layoutConfig, 6)), layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.w = frameLayout;
        addView(frameLayout);
        if (Intrinsics.areEqual(composedChapter.LIZ.LIZLLL.LIZIZ, "volume") && (!StringsKt__StringsKt.isBlank(composedChapter.LIZ.LJI)) && composedPage.LJ == 0) {
            String url = composedChapter.LIZ.LJI;
            BdpBitmapLoadCallback bdpBitmapLoadCallback = new BdpBitmapLoadCallback() { // from class: com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.ChapterContentReaderPage.3
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception exc) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                    BdpPool.postMain(new ALambdaS164S0400000_47(ChapterContentReaderPage.this, layoutConfig, listener, composedChapter, 8));
                }
            };
            Intrinsics.checkNotNullParameter(url, "url");
            ImageView imageView = new ImageView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context, 140.0f), (int) UIUtils.dip2Px(context, 140.0f)));
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(url);
            bdpLoadImageOptions.bitmapLoadCallback(bdpBitmapLoadCallback);
            bdpLoadImageOptions.concors(8L, 8L, 8L, 8L);
            bdpLoadImageOptions.centerCrop();
            bdpLoadImageOptions.into(imageView);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
            this.s = imageView;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 140.0f), (int) UIUtils.dip2Px(context, 140.0f), 49);
            layoutParams2.setMargins(0, this.o + ((int) UIUtils.dip2Px(context, 21.0f)), 0, 0);
            addView(this.s, layoutParams2);
        }
        if (!z && z2 && LJIILL()) {
            float fDip2Px2 = (layoutConfig.LIZIZ - UIUtils.dip2Px(context, 37.0f)) / 2;
            if (composedPage.LJIIIIZZ < fDip2Px2) {
                int i5 = (int) fDip2Px2;
                View viewLIZIZ = CommonAttachmentUtil.LIZIZ(context, LJFF(), layoutConfig.LJFF, i5, composedChapter.LIZ.LJIIIZ, 0);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 37.0f));
                layoutParams3.setMargins(0, i5, 0, 0);
                addView(viewLIZIZ, layoutParams3);
                this.q = true;
            }
        }
        if (this.n) {
            this.r = CommonAttachmentUtil.LIZ(context, layoutConfig.LJIIIZ, layoutConfig.LJIJJ, layoutConfig.LJIJJLI, layoutConfig.LJFF, layoutConfig.LJIL, layoutConfig.LJJ);
            addView(this.r, new FrameLayout.LayoutParams(-1, (int) layoutConfig.LJIJJ, 81));
        }
        if ((!z || LJIILJJIL()) && (f = this.u) != null) {
            Intrinsics.checkNotNull(f);
            int iFloatValue = iLJIJJ - (((int) f.floatValue()) + this.o);
            addView(CommonAttachmentUtil.LIZJ(context, layoutConfig.LJIIIZ, (int) layoutConfig.LIZ, iFloatValue, layoutConfig.LJJI, layoutConfig.LJJIII, layoutConfig.LJFF, layoutConfig.LJJIIJ, layoutConfig.LJJ, this.v), new FrameLayout.LayoutParams(-1, iFloatValue, 81));
        }
        if (layoutConfig.LJJIJL && !z) {
            if (this.l != null) {
                fDip2Px = layoutConfig.LIZ - UIUtils.dip2Px(context, ((r0.width() + 12.0f) + 8.0f) + 52.0f);
            } else {
                fDip2Px = UIUtils.dip2Px(context, 200.0f);
            }
            View viewLJ = CommonAttachmentUtil.LJ((int) fDip2Px, context, composedChapter.LIZ.LIZLLL.LJFF, new ALambdaS878S0100000_47(listener, 48), LJFF());
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 51);
            int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
            Rect rect2 = this.l;
            if (rect2 != null) {
                f2 = rect2.top;
            } else {
                f2 = 34.0f;
            }
            layoutParams4.setMargins(iDip2Px, (int) UIUtils.dip2Px(context, f2), 0, 0);
            addView(viewLJ, layoutParams4);
        }
    }
}
