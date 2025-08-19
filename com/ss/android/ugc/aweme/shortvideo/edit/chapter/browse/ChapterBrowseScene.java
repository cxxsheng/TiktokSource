package com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse;

import X.AbstractC2274651Dts;
import X.AbstractC770800U5j;
import X.C1115310f1K;
import X.C1373670lk2;
import X.C1897450zMq;
import X.C1897580zN3;
import X.C1897930zNc;
import X.C2268221DjV;
import X.C305410BrM;
import X.C680150QfK;
import X.C680170QfM;
import X.C759160TjT;
import X.C763960TrD;
import X.InterfaceC1881150ywY;
import X.InterfaceC1897080zMF;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897470zMs;
import X.InterfaceC1897500zMv;
import X.InterfaceC548100LUv;
import X.InterfaceC763910Tr8;
import X.InterfaceC763980TrF;
import Y.ACListenerS14S0300000_13;
import Y.ACListenerS49S0200000_37;
import Y.ATListenerS643S0100000_37;
import android.os.Bundle;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterBrowseTrackView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.upload.ChapterUploadComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class ChapterBrowseScene extends AbstractC770800U5j implements InterfaceC763910Tr8 {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final AbstractC2274651Dts b;
    public IChapterListScrollView c;
    public IChapterBrowseTrackView d;
    public IChapterBrowseTitleBarView e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12417m;
    public ViewGroup n;
    public Button o;
    public Button p;

    @Override // X.InterfaceC763910Tr8
    public final boolean onBackPressed() {
        if (this.b.isAdded(this) && this.b.isShowing(this)) {
            LLJJIJIIJIL();
            return true;
        }
        return false;
    }

    public final void LLJJIJIIJIL() {
        AbstractC2274651Dts abstractC2274651Dts = this.b;
        if ((abstractC2274651Dts instanceof AbstractC2274651Dts) && abstractC2274651Dts != null) {
            abstractC2274651Dts.hide(this, R.anim.bottom_out);
            if (SmartChapterExperiment.LIZ()) {
                ((InterfaceC1897470zMs) this.g.getValue(this, q[1])).mn(0.0f);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterBrowseScene.class, "backPressProcessorManager", "getBackPressProcessorManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/BackPressProcessorManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterBrowseScene.class, "chapterPreviewApiComponent", "getChapterPreviewApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/preview/ChapterPreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterBrowseScene.class, "videoChapterNaviComponent", "getVideoChapterNaviComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterBrowseScene.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterBrowseScene.class, "chapterUploadComponent", "getChapterUploadComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/upload/ChapterUploadComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterBrowseScene.class, "chapterContext", "getChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) throws Throwable {
        String string;
        List<ChapterDetail> listLJIIIZ;
        InterfaceC1897500zMv interfaceC1897500zMv;
        final InterfaceC1897460zMr interfaceC1897460zMr;
        final ChapterDetail chapterDetailLJIIZILJ;
        List<ChapterDetail> listLJIIIZ2;
        View obj;
        super.onVisibleChanged(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVisibleChanged visible = ");
        sb.append(z);
        C1115310f1K.LIZ("ChapterBrowseScene", StringBuilderCache.release(sb));
        if (z) {
            final IChapterListScrollView iChapterListScrollView = this.c;
            if (iChapterListScrollView != null) {
                InterfaceC1897500zMv interfaceC1897500zMv2 = iChapterListScrollView.e;
                if (interfaceC1897500zMv2 != null) {
                    interfaceC1897500zMv2.LIZIZ(iChapterListScrollView);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(iChapterListScrollView.g);
                InterfaceC1897500zMv interfaceC1897500zMv3 = iChapterListScrollView.e;
                if (interfaceC1897500zMv3 != null && (listLJIIIZ2 = interfaceC1897500zMv3.LJIIIZ()) != null) {
                    int i = 0;
                    for (Object obj2 : listLJIIIZ2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ChapterDetail chapterDetail = (ChapterDetail) obj2;
                        C1897450zMq c1897450zMq = iChapterListScrollView.f;
                        if (((LinkedList) c1897450zMq.LIZIZ).size() == 0) {
                            IChapterListScrollView iChapterListScrollView2 = c1897450zMq.LIZJ;
                            obj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(iChapterListScrollView2.h, R.layout.__res_0x7f0d0180, iChapterListScrollView2.g, false);
                            Intrinsics.checkNotNullExpressionValue(obj, "inflate(...)");
                        } else {
                            obj = (View) ((LinkedList) c1897450zMq.LIZIZ).poll();
                            Intrinsics.checkNotNullParameter(obj, "obj");
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(obj, R.id.dc1);
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(obj, R.id.dcw);
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(obj, R.id.dc2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(obj, R.id.mxa);
                        textView2.setText(String.valueOf(i2));
                        textView3.setText(chapterDetail.getDesc());
                        textView.setText(C305410BrM.LIZ((int) TimeUnit.MILLISECONDS.toSeconds(chapterDetail.getTimestamp())));
                        obj.setTag(chapterDetail);
                        iChapterListScrollView.g.addView(obj);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(obj, new ACListenerS14S0300000_13(iChapterListScrollView, obj, chapterDetail, 26));
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS49S0200000_37(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iChapterListScrollView, 8));
                        obj.setSelected(false);
                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        iChapterListScrollView.i.put(chapterDetail, obj);
                        i = i2;
                    }
                }
                iChapterListScrollView.g.requestLayout();
                InterfaceC1897500zMv interfaceC1897500zMv4 = iChapterListScrollView.e;
                if (interfaceC1897500zMv4 != null && (chapterDetailLJIIZILJ = interfaceC1897500zMv4.LJIIZILJ()) != null) {
                    TimonTransmit.android_view_View_postDelayed(iChapterListScrollView, new Runnable() { // from class: X.0Lbv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            iChapterListScrollView.LIZ(chapterDetailLJIIZILJ);
                        }
                    }, 10L);
                }
            }
            final IChapterBrowseTrackView iChapterBrowseTrackView = this.d;
            if (iChapterBrowseTrackView != null && (interfaceC1897500zMv = iChapterBrowseTrackView.b) != null && (interfaceC1897460zMr = iChapterBrowseTrackView.a) != null) {
                interfaceC1897460zMr.LIZJ(iChapterBrowseTrackView);
                interfaceC1897500zMv.LIZIZ(iChapterBrowseTrackView);
                TimonTransmit.android_view_View_postDelayed(iChapterBrowseTrackView, new Runnable() { // from class: X.0zMk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iChapterBrowseTrackView.c.LIZJ(interfaceC1897460zMr.LIZLLL());
                    }
                }, 20L);
                C1115310f1K.LIZ("ChapterBrowseTrackView", "onVisible");
            }
            IChapterBrowseTrackView iChapterBrowseTrackView2 = this.d;
            if (iChapterBrowseTrackView2 != null) {
                iChapterBrowseTrackView2.LIZ(((VideoChapterManager) this.i.getValue(this, q[3])).g);
            }
            IChapterBrowseTitleBarView iChapterBrowseTitleBarView = this.e;
            if (iChapterBrowseTitleBarView != null && SmartChapterExperiment.LIZ()) {
                InterfaceC1897500zMv interfaceC1897500zMv5 = iChapterBrowseTitleBarView.b;
                if (interfaceC1897500zMv5 == null || (listLJIIIZ = interfaceC1897500zMv5.LJIIIZ()) == null || (string = Integer.valueOf(listLJIIIZ.size()).toString()) == null) {
                    string = "";
                }
                String string2 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1111ee, string);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                TextView textView4 = iChapterBrowseTitleBarView.e;
                if (textView4 != null) {
                    textView4.setText(string2);
                    return;
                }
                return;
            }
            return;
        }
        IChapterListScrollView iChapterListScrollView3 = this.c;
        if (iChapterListScrollView3 != null) {
            iChapterListScrollView3.j = null;
            InterfaceC1897500zMv interfaceC1897500zMv6 = iChapterListScrollView3.e;
            if (interfaceC1897500zMv6 != null) {
                interfaceC1897500zMv6.LIZ(iChapterListScrollView3);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(iChapterListScrollView3.g);
        }
        IChapterBrowseTrackView iChapterBrowseTrackView3 = this.d;
        if (iChapterBrowseTrackView3 != null) {
            C1115310f1K.LIZ("ChapterBrowseTrackView", "onInvisible");
            InterfaceC1897460zMr interfaceC1897460zMr2 = iChapterBrowseTrackView3.a;
            if (interfaceC1897460zMr2 != null) {
                interfaceC1897460zMr2.LJ(iChapterBrowseTrackView3);
            }
            InterfaceC1897500zMv interfaceC1897500zMv7 = iChapterBrowseTrackView3.b;
            if (interfaceC1897500zMv7 != null) {
                interfaceC1897500zMv7.LIZIZ(iChapterBrowseTrackView3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterBrowseScene(C1897930zNc parentScene, ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = parentScene;
        this.f = C680170QfM.LIZ(this.a, C763960TrD.class);
        this.g = C680170QfM.LIZ(this.a, InterfaceC1897470zMs.class);
        this.h = C680170QfM.LIZ(this.a, InterfaceC763980TrF.class);
        this.i = C680170QfM.LIZ(this.a, VideoChapterManager.class);
        this.j = C680170QfM.LIZ(this.a, ChapterUploadComponent.class);
        this.k = C680170QfM.LIZ(this.a, C1897580zN3.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        List<ChapterDetail> listLJIIIZ;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (IChapterListScrollView) findViewById(R.id.dcz);
        this.d = (IChapterBrowseTrackView) findViewById(R.id.dcr);
        this.e = (IChapterBrowseTitleBarView) findViewById(R.id.dcq);
        this.o = (Button) findViewById(R.id.cpo);
        this.p = (Button) findViewById(R.id.cne);
        this.n = (ViewGroup) findViewById(R.id.ymm);
        IChapterListScrollView iChapterListScrollView = this.c;
        if (iChapterListScrollView != null) {
            ObjectContainer diContainer = this.a;
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            iChapterListScrollView.b = (InterfaceC1897080zMF) diContainer.LJII(null, InterfaceC1897080zMF.class);
            iChapterListScrollView.c = (InterfaceC548100LUv) diContainer.LJII(null, InterfaceC548100LUv.class);
            iChapterListScrollView.a = (ChapterMob) diContainer.LJII(null, ChapterMob.class);
            iChapterListScrollView.d = (InterfaceC1897460zMr) diContainer.LJII(null, InterfaceC1897460zMr.class);
            InterfaceC1897500zMv interfaceC1897500zMv = (InterfaceC1897500zMv) diContainer.LJII(null, InterfaceC1897500zMv.class);
            iChapterListScrollView.e = interfaceC1897500zMv;
            interfaceC1897500zMv.LIZIZ(iChapterListScrollView);
        }
        final IChapterBrowseTrackView iChapterBrowseTrackView = this.d;
        if (iChapterBrowseTrackView != null) {
            ObjectContainer diContainer2 = this.a;
            Intrinsics.checkNotNullParameter(diContainer2, "diContainer");
            final InterfaceC1897460zMr interfaceC1897460zMr = (InterfaceC1897460zMr) diContainer2.LJII(null, InterfaceC1897460zMr.class);
            final InterfaceC1897500zMv interfaceC1897500zMv2 = (InterfaceC1897500zMv) diContainer2.LJII(null, InterfaceC1897500zMv.class);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(iChapterBrowseTrackView.c, new ATListenerS643S0100000_37(interfaceC1897460zMr, 3));
            iChapterBrowseTrackView.c.setFrameScrollListener(new InterfaceC1881150ywY() { // from class: X.0zMj
                @Override // X.InterfaceC1881150ywY
                public final void LIZ() {
                    if (interfaceC1897460zMr.isPlaying()) {
                        return;
                    }
                    interfaceC1897460zMr.LJII(4, iChapterBrowseTrackView.c.getCurTimePosition());
                    IChapterBrowseTrackView iChapterBrowseTrackView2 = iChapterBrowseTrackView;
                    if (!iChapterBrowseTrackView2.e) {
                        iChapterBrowseTrackView2.e = true;
                        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                        AVPerformanceMonitor.LJIILIIL(iChapterBrowseTrackView2.f, "scroll", null, null, 12);
                    }
                }

                @Override // X.InterfaceC1881150ywY
                public final void LIZIZ() {
                    float pxPerMs;
                    C1115310f1K.LIZ("ChapterEditVideoTrackView", "onScrollIdle");
                    long jLIZLLL = interfaceC1897500zMv2.LIZLLL(iChapterBrowseTrackView.c.getCurTimePosition());
                    if (jLIZLLL != -1 && jLIZLLL != iChapterBrowseTrackView.c.getCurTimePosition()) {
                        FrameHorizontalScrollView frameHorizontalScrollView = iChapterBrowseTrackView.c;
                        float f = jLIZLLL;
                        C1878750ysg c1878750ysg = frameHorizontalScrollView.d;
                        if (c1878750ysg != null) {
                            pxPerMs = c1878750ysg.getPxPerMs();
                        } else {
                            pxPerMs = 0.0f;
                        }
                        int i = (int) (f * pxPerMs);
                        if (frameHorizontalScrollView.getScrollX() != i) {
                            frameHorizontalScrollView.i = false;
                            frameHorizontalScrollView.smoothScrollTo(i, 0);
                        }
                        interfaceC1897460zMr.LJII(4, jLIZLLL);
                        IChapterBrowseTrackView iChapterBrowseTrackView2 = iChapterBrowseTrackView;
                        iChapterBrowseTrackView2.d.LIZ(iChapterBrowseTrackView2.getContext());
                    }
                    IChapterBrowseTrackView iChapterBrowseTrackView3 = iChapterBrowseTrackView;
                    if (iChapterBrowseTrackView3.e) {
                        iChapterBrowseTrackView3.e = false;
                        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                        AVPerformanceMonitor.LJIIZILJ(iChapterBrowseTrackView3.f, "scroll_stop", "monitor-fps", AFLambdaS371S0000000_16.get$arr$(215));
                    }
                }
            });
            if (iChapterBrowseTrackView.a == null || r10.getVideoWidth() / r10.getVideoHeight() > 1.7777778f) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            iChapterBrowseTrackView.c.LIZIZ(interfaceC1897460zMr.LJIIIIZZ(), iRoundToInt, new VideoFrameCache(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new Size(iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
            iChapterBrowseTrackView.LIZ(interfaceC1897500zMv2.LJIIIZ());
            iChapterBrowseTrackView.a = interfaceC1897460zMr;
            iChapterBrowseTrackView.b = interfaceC1897500zMv2;
        }
        IChapterBrowseTitleBarView iChapterBrowseTitleBarView = this.e;
        if (iChapterBrowseTitleBarView != null) {
            ObjectContainer diContainer3 = this.a;
            Intrinsics.checkNotNullParameter(diContainer3, "diContainer");
            iChapterBrowseTitleBarView.a = (InterfaceC1897460zMr) diContainer3.LJII(null, InterfaceC1897460zMr.class);
            iChapterBrowseTitleBarView.b = (InterfaceC1897500zMv) diContainer3.LJII(null, InterfaceC1897500zMv.class);
            iChapterBrowseTitleBarView.c = (ChapterMob) diContainer3.LJII(null, ChapterMob.class);
            iChapterBrowseTitleBarView.d = (InterfaceC548100LUv) diContainer3.LJII(null, InterfaceC548100LUv.class);
            diContainer3.LJII(null, C1897580zN3.class);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iChapterBrowseTitleBarView, R.id.dur);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C759160TjT.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS868S0100000_37(iChapterBrowseTitleBarView, 367));
            }
            if (SmartChapterExperiment.LIZ()) {
                InterfaceC1897500zMv interfaceC1897500zMv3 = iChapterBrowseTitleBarView.b;
                if (interfaceC1897500zMv3 == null || (listLJIIIZ = interfaceC1897500zMv3.LJIIIZ()) == null || (string = Integer.valueOf(listLJIIIZ.size()).toString()) == null) {
                    string = "";
                }
                String string2 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1111ee, string);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                TextView textView = iChapterBrowseTitleBarView.e;
                if (textView != null) {
                    textView.setText(string2);
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iChapterBrowseTitleBarView, R.id.dur);
                if (appCompatTextView != null) {
                    C759160TjT.LJ(appCompatTextView);
                    appCompatTextView.setCompoundDrawables(null, null, null, null);
                    C1373670lk2.LIZLLL(appCompatTextView, new ALambdaS868S0100000_37(iChapterBrowseTitleBarView, 368));
                }
            }
        }
        ((C763960TrD) this.f.getValue(this, q[0])).LIZ(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ca__res_0x7f0a1370);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS868S0100000_37(this, 365));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s1l);
        this.f12417m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, AFLambdaS335S0000000_37.get$arr$(656));
        }
        if (SmartChapterExperiment.LIZ()) {
            ViewGroup viewGroup = this.n;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIIIZZ(viewGroup);
            }
        } else {
            ViewGroup viewGroup2 = this.n;
            if (viewGroup2 != null) {
                ViewExtensionsKt.makeGone(viewGroup2);
            }
        }
        Button button = this.o;
        if (button != null) {
            C1373670lk2.LIZLLL(button, new ALambdaS868S0100000_37(this, 363));
        }
        Button button2 = this.p;
        if (button2 != null) {
            C1373670lk2.LIZLLL(button2, new ALambdaS868S0100000_37(this, 364));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d017e, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
