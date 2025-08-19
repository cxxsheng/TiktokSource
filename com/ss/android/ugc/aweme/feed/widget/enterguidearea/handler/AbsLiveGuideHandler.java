package com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler;

import X.C0ZVG;
import X.C1EWD;
import X.C920570ZxE;
import X.C920580ZxF;
import X.C920590ZxG;
import X.C920610ZxI;
import X.C920620ZxJ;
import X.C920630ZxK;
import X.C921650Zyy;
import X.InterfaceC917520ZsJ;
import X.InterfaceC920560ZxD;
import X.InterfaceC920600ZxH;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class AbsLiveGuideHandler implements InterfaceC917520ZsJ {
    public static int LJIIZILJ;
    public final VHPreviewContext LIZ;
    public final C0ZVG LIZIZ;
    public final View LIZJ;
    public Aweme LIZLLL;
    public Room LJ;
    public InterfaceC920560ZxD LJFF;
    public InterfaceC920600ZxH LJI;
    public ViewGroup LJII;
    public ViewGroup LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ViewGroup LJIIJ;
    public Disposable LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;

    public abstract InterfaceC920560ZxD LJIIL(Aweme aweme, Context context, ViewGroup viewGroup);

    @Override // X.InterfaceC917520ZsJ
    public void unload() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LJFF() {
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onViewHolderUnSelect");
        InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
        if (interfaceC920560ZxD != null) {
            interfaceC920560ZxD.LIZJ();
        }
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZ() {
        InterfaceC920560ZxD interfaceC920560ZxD;
        this.LJIILIIL = false;
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onTryStopAnimationWhenScrollStart");
        if (C920570ZxE.LIZ().LIZLLL() && (interfaceC920560ZxD = this.LJFF) != null) {
            interfaceC920560ZxD.LIZJ();
        }
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZLLL() {
        this.LJIILIIL = true;
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onTryStartAnimationWhenScrolledIdle");
        if (C920570ZxE.LIZ().LIZLLL()) {
            LJIILJJIL();
        }
    }

    public final boolean LJIIJJI() {
        C920620ZxJ c920620ZxJLIZ = LivePreviewLiteEnterContainerOpt.LIZ();
        if (c920620ZxJLIZ != null && c920620ZxJLIZ.LIZ() && !(this instanceof LiveAutoEnterGuideHandler)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC917520ZsJ
    public final void onHolderPause() {
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onHolderPause");
        InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
        if (interfaceC920560ZxD != null) {
            interfaceC920560ZxD.LIZJ();
        }
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIJJI = null;
        this.LJIIL = false;
        this.LJIILJJIL = true;
    }

    @Override // X.InterfaceC917520ZsJ
    public void onHolderResume() {
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onHolderResume");
        LJIILJJIL();
        if (this.LJIILJJIL) {
            LJIILIIL(true);
        }
        this.LJIILJJIL = false;
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZIZ() {
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onStopPreview");
        InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
        if (interfaceC920560ZxD != null) {
            interfaceC920560ZxD.LIZJ();
        }
        InterfaceC920600ZxH interfaceC920600ZxH = this.LJI;
        if (interfaceC920600ZxH != null) {
            interfaceC920600ZxH.LIZIZ();
        }
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIJJI = null;
        this.LJIIL = false;
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartPreview, isSelected = ");
        sb.append(this.LIZ.c);
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", StringBuilderCache.release(sb));
        if (this.LIZ.c) {
            LJIILJJIL();
        }
        InterfaceC920600ZxH interfaceC920600ZxH = this.LJI;
        if (interfaceC920600ZxH != null) {
            interfaceC920600ZxH.LIZJ();
        }
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LJ() {
        Context context;
        int i;
        IRoom liveRoom;
        ILiveStatusInfo liveStatusInfo;
        InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
        if (interfaceC920560ZxD != null) {
            Fragment fragment = this.LIZ.z;
            String string = null;
            if (fragment != null && (context = fragment.getContext()) != null) {
                Aweme aweme = this.LIZLLL;
                if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (liveStatusInfo = liveRoom.getLiveStatusInfo()) != null && liveStatusInfo.getLiveStatus() == 2) {
                    i = R.string.__res_0x7f115253;
                } else {
                    i = R.string.__res_0x7f115216;
                }
                string = context.getString(i);
            }
            interfaceC920560ZxD.LIZIZ(string);
        }
    }

    public final void LJIILJJIL() {
        InterfaceC920560ZxD interfaceC920560ZxD;
        if (C920570ZxE.LIZ().LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStartAnim  isFirstFramed=");
            sb.append(this.LJIIL);
            C1EWD.LIZJ(3, "AbsLiveGuideHandler", StringBuilderCache.release(sb));
            if (this.LJIIL && (interfaceC920560ZxD = this.LJFF) != null) {
                interfaceC920560ZxD.LIZ();
                return;
            }
            return;
        }
        InterfaceC920560ZxD interfaceC920560ZxD2 = this.LJFF;
        if (interfaceC920560ZxD2 == null) {
            return;
        }
        interfaceC920560ZxD2.LIZ();
    }

    @Override // X.InterfaceC917520ZsJ
    public void unbind() {
        this.LJIILJJIL = false;
        this.LIZLLL = null;
        InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
        if (interfaceC920560ZxD != null) {
            interfaceC920560ZxD.unbind();
        }
        InterfaceC920600ZxH interfaceC920600ZxH = this.LJI;
        if (interfaceC920600ZxH != null) {
            interfaceC920600ZxH.unBind();
        }
        ViewGroup viewGroup = this.LJIIIIZZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.LJIIIZ;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        ViewGroup viewGroup3 = this.LJIIIZ;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        this.LJI = null;
    }

    @Override // X.InterfaceC917520ZsJ
    public void LJIIIIZZ() {
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        Aweme aweme;
        PreviewGuide previewGuide2;
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onViewHolderSelect");
        LJIILJJIL();
        LJIILIIL(true);
        Room room = this.LJ;
        if (room != null) {
            PreviewExposeData previewExposeData2 = room.exposeData;
            if (((previewExposeData2 != null && (previewGuide2 = previewExposeData2.getPreviewGuide()) != null && previewGuide2.getType() == 10012) || ((previewExposeData = room.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null && previewGuide.getType() == 10001)) && (aweme = this.LIZLLL) != null) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZ = "homepage_hot";
                liveLogParamLJFF.LIZIZ = "live_cell";
                liveLogParamLJFF.LJ = "click";
                liveLogParamLJFF.LIZJ("icon_name", "gem_task");
                liveLogParamLJFF.LIZJ("icon_position", "feed_liveplay_btn");
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_show", liveLogParamLJFF);
            }
        }
    }

    @Override // X.InterfaceC917520ZsJ
    public final void onFirstFrame() {
        C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onFirstFrame_start");
        if (C920570ZxE.LIZ().LIZJ()) {
            if (C920570ZxE.LIZ().LIZIZ() > 0) {
                Disposable disposable = this.LJIIJJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LJIIJJI = null;
                this.LJIIJJI = Observable.timer(C920570ZxE.LIZ().LIZIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 502), 184));
                return;
            }
            this.LJIIL = true;
            if (!this.LIZ.c || !this.LJIILIIL) {
                return;
            }
            C1EWD.LIZJ(3, "AbsLiveGuideHandler", "onFirstFrame_end");
            InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
            if (interfaceC920560ZxD == null) {
                return;
            }
            interfaceC920560ZxD.LIZ();
        }
    }

    @Override // X.InterfaceC917520ZsJ
    public void onLoad() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        View view = this.LIZJ;
        ViewGroup viewGroup4 = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aju);
        } else {
            viewGroup = null;
        }
        this.LJII = viewGroup;
        View view2 = this.LIZJ;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kd__res_0x7f0a46c2);
        } else {
            viewGroup2 = null;
        }
        this.LJIIIIZZ = viewGroup2;
        View view3 = this.LIZJ;
        if (view3 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kd_);
        } else {
            viewGroup3 = null;
        }
        this.LJIIJ = viewGroup3;
        View view4 = this.LIZJ;
        if (view4 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.h4__res_0x7f0a3831);
        }
        this.LJIIIZ = viewGroup4;
        LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r11 = this;
            boolean r0 = X.C920130ZwW.LIZ
            r2 = 1
            if (r0 == 0) goto Lbd
            r0 = 265(0x109, float:3.71E-43)
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r7 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L18:
            android.view.ViewGroup r6 = r11.LJII
            if (r6 == 0) goto L99
            android.view.ViewGroup$LayoutParams r5 = r6.getLayoutParams()
            boolean r0 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L99
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            if (r5 == 0) goto L99
            boolean r0 = r11.LJIIJJI()
            r8 = 0
            if (r0 == 0) goto Lb1
            X.0ZxJ r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt.LIZ()
            if (r0 == 0) goto La0
            int r0 = r0.LIZIZ()
            if (r0 != 0) goto La0
        L3b:
            X.0ZxJ r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt.LIZ()
            r3 = 0
            if (r0 == 0) goto L9d
            long r0 = r0.LIZLLL()
        L47:
            float r9 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r9, r0)
            int r10 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            X.0ZxJ r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt.LIZ()
            if (r0 == 0) goto L9a
            long r0 = r0.LIZJ()
        L62:
            float r9 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r9, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r6.setPadding(r8, r10, r8, r0)
            X.0ZxJ r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt.LIZ()
            if (r0 == 0) goto L80
            long r3 = r0.LIZJ()
        L80:
            float r1 = (float) r3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r7 = r7 - r0
            r11.LJIILL = r2
        L94:
            r5.bottomMargin = r7
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r5)
        L99:
            return
        L9a:
            r0 = 0
            goto L62
        L9d:
            r0 = 0
            goto L47
        La0:
            int r1 = com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler.LJIIZILJ
            X.0ZxJ r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt.LIZ()
            if (r0 == 0) goto Laf
            int r0 = r0.LIZIZ()
        Lac:
            if (r1 >= r0) goto Lb1
            goto L3b
        Laf:
            r0 = 0
            goto Lac
        Lb1:
            boolean r0 = r11.LJIIJJI()
            if (r0 == 0) goto L94
            r6.setPadding(r8, r8, r8, r8)
            r11.LJIILL = r8
            goto L94
        Lbd:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.LIZLLL
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJII(r0)
            if (r0 == 0) goto Lda
            r0 = 294(0x126, float:4.12E-43)
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r7 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L18
        Lda:
            r0 = 198(0xc6, float:2.77E-43)
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r7 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler.LJIIIZ():void");
    }

    public final boolean LJIIJ() {
        Object next;
        boolean z;
        IRoom liveRoom;
        IPreviewExposeData exposeData;
        IPreviewGuide previewGuide;
        C920580ZxF c920580ZxF = (C920580ZxF) ABManager.getInstance().getValueSafely(true, "live_preview_guide_biz_disable_setting", 31744, C920580ZxF.class, C920610ZxI.LIZ);
        if (c920580ZxF == null) {
            c920580ZxF = new C920580ZxF();
        }
        if (!c920580ZxF.LIZIZ()) {
            return true;
        }
        List<C920590ZxG> listLIZ = c920580ZxF.LIZ();
        Boolean boolValueOf = null;
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C920590ZxG c920590ZxG = (C920590ZxG) next;
                    Aweme aweme = this.LIZLLL;
                    if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (exposeData = liveRoom.getExposeData()) != null && (previewGuide = exposeData.getPreviewGuide()) != null && c920590ZxG.LIZ() == previewGuide.getType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C920590ZxG c920590ZxG2 = (C920590ZxG) next;
            if (c920590ZxG2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.j);
                sb.append('-');
                sb.append(this.LIZ.v1);
                String strRelease = StringBuilderCache.release(sb);
                List<String> listLIZIZ = c920590ZxG2.LIZIZ();
                if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    Iterator<T> it2 = listLIZIZ.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next(), strRelease)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            }
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL(boolean z) {
        Aweme aweme;
        String ownerUserIdString;
        Long lValueOf;
        C920630ZxK.LIZ.getClass();
        if (!C920630ZxK.LIZIZ && (aweme = this.LIZLLL) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Room room = this.LJ;
            String str = null;
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
            Room room2 = this.LJ;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
            VHPreviewContext vHPreviewContext = this.LIZ;
            if (vHPreviewContext != null) {
                str = vHPreviewContext.j;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            if (z) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_area_show", mapBuilder, "com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler", "com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler", "logWindowArea", "(Z)V", "0");
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_area_play", mapBuilder, "com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler", "com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler", "logWindowArea", "(Z)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0135  */
    @Override // X.InterfaceC917520ZsJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJI(com.ss.android.ugc.aweme.feed.model.Aweme r15, X.C922050Zzc r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, X.0Zzc):void");
    }

    public AbsLiveGuideHandler(VHPreviewContext previewContext, C0ZVG c0zvg, View view) {
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.LIZ = previewContext;
        this.LIZIZ = c0zvg;
        this.LIZJ = view;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 725));
    }
}
