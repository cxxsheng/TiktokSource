package com.ss.android.ugc.aweme.services;

import X.AbstractC747860TFd;
import X.C017W;
import X.C017X;
import X.C0RK8;
import X.C0RZF;
import X.C0T8R;
import X.C1289670jYY;
import X.C13B7;
import X.C1G59;
import X.C2318591FiY;
import X.C424420Gdp;
import X.C765060Tsz;
import X.InterfaceC1386240m4J;
import X.InterfaceC1388040m7D;
import X.InterfaceC1396420mKj;
import X.InterfaceC1883190yzq;
import X.InterfaceC1883220yzt;
import X.InterfaceC21449218q7;
import X.InterfaceC2285161EPv;
import X.InterfaceC2318561FiV;
import X.InterfaceC697670RIc;
import X.InterfaceC718480S0d;
import X.InterfaceC765020Tsv;
import X.InterfaceC765210TtE;
import Y.AConsumerS124S0100000_37;
import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.external.ability.CreativeMonitorInterceptorDelegate;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.navigation.CameraClientNavigationImpl;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import com.ss.android.ugc.aweme.services.storage.AVStorageManagerImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.impl.CreativeNetworkServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleActionSheetServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleDialogServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleProgressServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleToastServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper$popOverMonitor$1;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS145S0101000_49;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class AVInitializerConfigProviderServiceImpl implements IAVInitialIzerConfigProviderService {
    public static volatile AVInitializerConfigProviderServiceImpl singletonServiceImplInstanceOfSPI;
    public InterfaceC765020Tsv sAPI;

    public static AVInitializerConfigProviderServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (AVInitializerConfigProviderServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new AVInitializerConfigProviderServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static /* synthetic */ AVStorageManagerImpl lambda$semisugar$$init$$0() {
        return new AVStorageManagerImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public Application getApplication() {
        return ApplicationHolder.getApplication();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC21449218q7 getBehaviorReporter() {
        return new InterfaceC21449218q7() { // from class: com.ss.android.ugc.aweme.services.AVInitializerConfigProviderServiceImpl.1
            @Override // X.InterfaceC21449218q7
            public void event(String str) {
                RuntimeBehaviorServiceDiff.INSTANCE.event(str);
            }

            @Override // X.InterfaceC21449218q7
            public void event(String str, String str2) {
                RuntimeBehaviorServiceDiff.INSTANCE.event(str, str2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public C0RZF getCameraClientNavigator() {
        return new CameraClientNavigationImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC1883220yzt getICreativeMonitorInterceptor() {
        return new InterfaceC1883220yzt() { // from class: com.ss.android.ugc.aweme.services.AVInitializerConfigProviderServiceImpl.2
            @Override // X.InterfaceC1883220yzt
            public boolean beforeInterceptor(String str) {
                if (CreativeMonitorExperiment.LIZ(str)) {
                    return true;
                }
                return CreativeMonitorInterceptorDelegate.LIZ.beforeInterceptor(str);
            }

            @Override // X.InterfaceC1883220yzt
            public boolean interceptor(String str, Map<String, String> paramsMap) {
                Map<String, Integer> map;
                Map<String, Integer> map2;
                if (str.startsWith("tool_performance_")) {
                    String str2 = paramsMap.get("creation_id");
                    String str3 = paramsMap.get("shoot_way");
                    if (TextUtils.isEmpty(str2)) {
                        paramsMap.put("creation_id", C424420Gdp.LIZ.LIZIZ);
                    }
                    if (TextUtils.isEmpty(str3)) {
                        paramsMap.put("shoot_way", C424420Gdp.LIZ.LIZ);
                    }
                }
                if ("shoot".equals(str)) {
                    paramsMap.put("from_group_id", C1289670jYY.LIZIZ());
                    paramsMap.putAll(C2318591FiY.LIZLLL(C2318591FiY.LIZIZ()));
                    AVInitializerImpl.LIZ(Boolean.TRUE, paramsMap);
                }
                if ("enter_album_page".equals(str)) {
                    AVInitializerImpl.LIZ(Boolean.FALSE, paramsMap);
                }
                if ("record_video".equals(str)) {
                    AVInitializerImpl.LIZ(Boolean.FALSE, paramsMap);
                }
                if (("shoot".equals(str) || "prop_shoot".equals(str)) && paramsMap.containsKey("is_ui_shoot") && "true".equals(paramsMap.get("is_ui_shoot"))) {
                    return true;
                }
                String str4 = C0T8R.LIZ;
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                if (C0T8R.LIZIZ.contains(str)) {
                    Iterator it = ((ArrayList) C0T8R.LIZJ).iterator();
                    while (it.hasNext()) {
                        ((AbstractC747860TFd) it.next()).LIZ(str, paramsMap);
                    }
                }
                if (C017X.LIZJ && (map2 = C017X.LIZIZ) != null && map2.containsKey(str)) {
                    try {
                        C13B7 networkQuality = TTNetInit.getNetworkQuality();
                        if (networkQuality != null) {
                            paramsMap.put("common_net_quality_http_rtt", String.valueOf(networkQuality.LIZIZ));
                            paramsMap.put("common_net_quality_transport_rtt", String.valueOf(networkQuality.LIZ));
                            paramsMap.put("common_net_quality_download_speed", String.valueOf(networkQuality.LIZJ));
                        }
                        paramsMap.put("common_net_quality_connect_type", String.valueOf(TTNetInit.getEffectiveConnectionType()));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.per40.per41", "anet1quap", "java/lang/Throwable", ProfileManager.VERSION);
                        Log.e("PerfNetQualityUtils", "msg:" + th.getMessage());
                    }
                }
                if (C017W.LIZJ && (map = C017W.LIZIZ) != null && map.containsKey(str)) {
                    C0RK8 c0rk8 = C0RK8.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ToolsMobWriteALog:");
                    sb.append(str);
                    sb.append(", params:");
                    sb.append(paramsMap);
                    ToolsLogUtil.i(c0rk8, StringBuilderCache.release(sb));
                }
                try {
                    C1G59.LJIILIIL(new ToolsLogBusiness() { // from class: X.0Rin
                    }, str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.AVInitializerConfigProviderServiceImpl$2", "interceptor", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (CreativeMonitorInterceptorDelegate.LIZ.interceptor(str, paramsMap)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC2318561FiV getICreativeNetworkService() {
        return new CreativeNetworkServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC718480S0d getICreativeStyleActionSheetService() {
        return new CreativeStyleActionSheetServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC1388040m7D getICreativeStyleDialogService() {
        return new CreativeStyleDialogServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC1386240m4J getICreativeStylePopoverService() {
        return new InterfaceC1386240m4J() { // from class: X.0m4B
            @Override // X.InterfaceC1386240m4J
            public final InterfaceC1386040m3z LIZ(Activity activity, final C1386130m48 builder) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(builder, "builder");
                DuxPopover.Builder builder2 = new DuxPopover.Builder(activity);
                Integer num = builder.LIZ.LIZJ;
                if (num != null) {
                    builder2.setBgColor(num.intValue());
                }
                C1386110m46 c1386110m46 = builder.LIZ;
                builder2.LJJIJ = c1386110m46.LJJII;
                View view = c1386110m46.LIZ;
                if (view != null) {
                    builder2.setView(view);
                }
                C1386110m46 c1386110m462 = builder.LIZ;
                builder2.LIZLLL = c1386110m462.LJIIIIZZ;
                builder2.setXOffset(c1386110m462.LJI);
                builder2.setYOffset(builder.LIZ.LJII);
                builder2.setUseDefaultView(builder.LIZ.LIZLLL);
                builder2.setAutoDismissDelayMillis(builder.LIZ.LIZIZ);
                builder2.setOutSideTouchable(builder.LIZ.LJ);
                C1386110m46 c1386110m463 = builder.LIZ;
                builder2.LJI = c1386110m463.LJIJ;
                builder2.setNeedArrow(c1386110m463.LJFF);
                builder2.showAsDropDown(builder.LIZ.LJJIII);
                C1386110m46 c1386110m464 = builder.LIZ;
                if (c1386110m464.LJJIIJ) {
                    builder2.LIZJ(c1386110m464.LJIIJ);
                    builder2.LIZIZ(builder.LIZ.LJIIJJI);
                }
                C1386110m46 c1386110m465 = builder.LIZ;
                builder2.LJJJI = c1386110m465.LJJIIJ;
                builder2.setNeedShadow(c1386110m465.LJJIIJZLJL);
                C1386110m46 c1386110m466 = builder.LIZ;
                builder2.LJJIIJZLJL = c1386110m466.LJJIIZ;
                builder2.LJJII = c1386110m466.LJJIIZI;
                builder2.LJFF = c1386110m466.LJJIJ;
                builder2.LJJJ = c1386110m466.LJJIJIIJI;
                String str = c1386110m466.LJIIL;
                if (str != null) {
                    builder2.setBubbleText(str);
                }
                Integer num2 = builder.LIZ.LJIILJJIL;
                if (num2 != null) {
                    builder2.LJIJ = num2.intValue();
                }
                Float f = builder.LIZ.LJIILIIL;
                if (f != null) {
                    builder2.setTextSize(f.floatValue());
                }
                Float f2 = builder.LIZ.LJIILL;
                if (f2 != null) {
                    builder2.LJJ = f2.floatValue();
                }
                Typeface typeface = builder.LIZ.LJIILLIIL;
                if (typeface != null) {
                    builder2.setTypeface(typeface);
                }
                C1386110m46 c1386110m467 = builder.LIZ;
                builder2.LJJIJLIJ = c1386110m467.LJJIJIIJIL;
                Float f3 = c1386110m467.LJJIJL;
                if (f3 != null) {
                    builder2.LJJIJIL = Float.valueOf(f3.floatValue());
                }
                Float f4 = builder.LIZ.LJJIJLIJ;
                if (f4 != null) {
                    builder2.LJJIJIL = Float.valueOf(f4.floatValue());
                }
                builder2.LJJIII = builder.LIZ.LJJIJIL;
                builder2.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0m4C
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        C1386110m46 c1386110m468 = builder.LIZ;
                        CreativeMonitorExperiment.LJII("av_uikit", new UIKitEventMonitorHelper$popOverMonitor$1(c1386110m468.LJIIL, c1386110m468.LJJIFFI, c1386110m468.LIZIZ, 2));
                        InterfaceC1386190m4E interfaceC1386190m4E = builder.LIZ.LJJ;
                        if (interfaceC1386190m4E != null) {
                            interfaceC1386190m4E.bubbleDismiss();
                        }
                    }
                });
                builder2.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0m4A
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                        InterfaceC1386140m49 interfaceC1386140m49 = builder.LIZ.LJIL;
                        if (interfaceC1386140m49 != null) {
                            interfaceC1386140m49.clickBubble();
                        }
                    }
                });
                builder2.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0m4D
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        C1386110m46 c1386110m468 = builder.LIZ;
                        CreativeMonitorExperiment.LJII("av_uikit", new UIKitEventMonitorHelper$popOverMonitor$1(c1386110m468.LJIIL, c1386110m468.LJJIFFI, c1386110m468.LIZIZ, 1));
                        InterfaceC1386200m4F interfaceC1386200m4F = builder.LIZ.LJJI;
                        if (interfaceC1386200m4F != null) {
                            interfaceC1386200m4F.bubbleShow();
                        }
                    }
                };
                DuxPopover duxPopoverBuild = builder2.build();
                duxPopoverBuild.setFocusable(builder.LIZ.LJIJI);
                duxPopoverBuild.setEnableAutoDismiss(builder.LIZ.LJIIZILJ);
                return new InterfaceC1386040m3z() { // from class: X.0hnR
                    public final DuxPopover LIZ;

                    @Override // X.InterfaceC1386040m3z
                    public final PopupWindow LJIIIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LIZ() {
                        this.LIZIZ.LJFF();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LIZJ() {
                        DuxPopover duxPopover = this.LIZ;
                        duxPopover.LJJJ = null;
                        duxPopover.LJJJI = null;
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final int LJ() {
                        return this.LIZIZ.getBubbledWidth();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final int LJI() {
                        return this.LIZIZ.LJI();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final int LJIIL() {
                        return this.LIZIZ.LJIIIIZZ();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void dismiss() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.LIZIZ);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final View getContentView() {
                        return this.LIZIZ.LJIIJJI();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final int getMeasuredHeight() {
                        return this.LIZIZ.LJIIIZ();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final int getMeasuredWidth() {
                        return this.LIZIZ.getMeasuredWidth();
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final boolean isShowing() {
                        return this.LIZIZ.isShowing();
                    }

                    {
                        this.LIZ = this.LIZIZ;
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJIIIIZZ(View anchor) {
                        Intrinsics.checkNotNullParameter(anchor, "anchor");
                        PopoverHelper.LIZ.showPopoverSmartlyEdge(this.LIZIZ, anchor, 80, false, 0.0f, 0, 0, false);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJFF(ViewGroup anchor) {
                        int measuredWidth;
                        Intrinsics.checkNotNullParameter(anchor, "anchor");
                        DuxPopover duxPopover = this.LIZIZ;
                        duxPopover.getClass();
                        int iLIZ = C1222060hnV.LIZ(48);
                        if (!duxPopover.LJJIIZ.isFinishing() && anchor.getWindowToken() != null) {
                            duxPopover.LIZ = iLIZ;
                            DuxPopoverLayout duxPopoverLayout = duxPopover.LJJIFFI;
                            DuxPopoverLayout duxPopoverLayout2 = null;
                            if (duxPopoverLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                                duxPopoverLayout = null;
                            }
                            duxPopover.LJJIIJ = duxPopoverLayout.getPadding();
                            int iLJIIJ = DuxPopover.LJIIJ(iLIZ);
                            duxPopover.LJIILIIL();
                            if (iLIZ != 48 && iLIZ != 80) {
                                measuredWidth = duxPopover.LJIIIZ();
                            } else {
                                measuredWidth = duxPopover.getMeasuredWidth();
                            }
                            duxPopover.LIZIZ = measuredWidth / 2.0f;
                            DuxPopoverLayout duxPopoverLayout3 = duxPopover.LJJIFFI;
                            if (duxPopoverLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                            } else {
                                duxPopoverLayout2 = duxPopoverLayout3;
                            }
                            duxPopoverLayout2.f7514m = duxPopover.LIZIZ + duxPopover.LIZJ;
                            duxPopoverLayout2.n = iLJIIJ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(anchor);
                            anchor.addView(duxPopover.getContentView());
                            duxPopover.LJJIII = false;
                        }
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJIIJJI(Animator inAnimator, Animator outAnimator) {
                        Intrinsics.checkNotNullParameter(inAnimator, "inAnimator");
                        Intrinsics.checkNotNullParameter(outAnimator, "outAnimator");
                        DuxPopover duxPopover = this.LIZ;
                        duxPopover.getClass();
                        duxPopover.LJJJ = inAnimator;
                        duxPopover.LJJJI = outAnimator;
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJIILIIL(View view2, int i, boolean z) {
                        this.LIZIZ.show(view2, i, z);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LIZLLL(View view2, int i, float f5, int i2) {
                        this.LIZIZ.LJIJ(view2, i, f5, i2);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LIZIZ(View parent, int i, boolean z, Rect position) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(position, "position");
                        this.LIZIZ.LJII(parent, i, z, position);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJIILJJIL(float f5, int i, int i2, int i3, View anchor) {
                        Intrinsics.checkNotNullParameter(anchor, "anchor");
                        this.LIZIZ.LJIILL(f5, i, i2, i3, anchor);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJII(View view2, int i, boolean z, float f5, int i2, int i3) {
                        this.LIZIZ.show(view2, i, z, f5, i2, i3);
                    }

                    @Override // X.InterfaceC1386040m3z
                    public final void LJIIJ(View anchor, boolean z, float f5, int i, int i2, boolean z2) {
                        Intrinsics.checkNotNullParameter(anchor, "anchor");
                        PopoverHelperKt.showPopoverSmartly(this.LIZIZ, anchor, 48, z, f5, i, i2, z2);
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC1883190yzq getICreativeStyleProgressService() {
        return new CreativeStyleProgressServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC2285161EPv getICreativeStyleSnackBarService() {
        return new InterfaceC2285161EPv() { // from class: X.1EPt
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2, types: [T, android.widget.ImageView] */
            /* JADX WARN: Type inference failed for: r1v3, types: [T, android.view.View, android.widget.ImageView, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v6, types: [T, com.bytedance.dux.widget.DuxCircleImageView, java.lang.Object] */
            @Override // X.InterfaceC2285161EPv
            public final C0TT8 LIZ(Activity activity, C2285151EPu config) {
                NoticeExtra noticeExtra;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(config, "config");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = config.LIZLLL;
                if (C0TT7.LIZ[config.LJIILL.ordinal()] == 1) {
                    noticeExtra = NoticeBiz.CREATIVE_DELETE_POST.INSTANCE;
                } else {
                    noticeExtra = NoticeBiz.CREATIVE_POST_RESHOOT.INSTANCE;
                }
                DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, noticeExtra);
                T t2 = objectRef.element;
                if (t2 != 0) {
                    builder.setLeftView((View) t2);
                } else if (config.LIZ) {
                    DuxAvatar duxAvatar = new DuxAvatar(activity, null, 14);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxAvatar, new ViewGroup.LayoutParams(-2, -2));
                    duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_32);
                    duxAvatar.setAvatarInset(0);
                    ?? contentImageView = duxAvatar.getContentImageView();
                    Drawable drawable = config.LIZIZ;
                    if (drawable != null) {
                        duxAvatar.setAvatar(drawable);
                    }
                    Function1<ImageView, Unit> function1 = config.LIZJ;
                    if (function1 != 0) {
                        function1.invoke(contentImageView);
                    }
                    objectRef.element = contentImageView;
                    builder.setLeftView(duxAvatar);
                } else {
                    ?? imageView = new ImageView(activity);
                    imageView.setImageTintList(ContextCompat.getColorStateList(activity, R.color.TextReverse));
                    imageView.setImageResource(R.drawable.__res_0x7f082b29);
                    Drawable drawable2 = config.LIZIZ;
                    if (drawable2 != null) {
                        imageView.setImageDrawable(drawable2);
                    }
                    Function1<ImageView, Unit> function12 = config.LIZJ;
                    if (function12 != 0) {
                        function12.invoke(imageView);
                    }
                    objectRef.element = imageView;
                    builder.setLeftView(imageView);
                }
                builder.setLeftTitle(config.LJ);
                builder.setLeftTextAttrs(config.LJFF);
                builder.setRightTitle(config.LJII);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061bfd);
                builder.setRightTextAttrs(new ALambdaS145S0101000_49(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, config, 0));
                builder.setUseButtonStyleAtEnd(config.LJI);
                builder.setRightIcon(R.drawable.__res_0x7f082ae9);
                Drawable drawable3 = config.LJIIIZ;
                if (drawable3 != null) {
                    builder.setRightIcon(drawable3);
                }
                builder.setRightIconAttrs(new ALambdaS145S0101000_49(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, config, 1));
                builder.setOutsideTouchable(config.LJIIJJI);
                if (config.LJIIL < 0) {
                    builder.setEnableAutoDismiss(false);
                } else {
                    builder.setEnableAutoDismiss(true);
                    long j = config.LJIIL;
                    if (j > 0) {
                        builder.setDuration(j);
                    }
                }
                builder.setPopViewClickAction(new ALambdaS933S0100000_49(config, 243));
                builder.setCallback(new InterfaceC2285111EPq(config) { // from class: X.0TW2
                    public final C0TTD LIZ;

                    {
                        this.LIZ = config.LJIILJJIL;
                    }

                    @Override // X.InterfaceC2285111EPq
                    public final void LIZ(DuxPopupNotice obj) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                    }

                    @Override // X.InterfaceC2285111EPq
                    public final void LIZIZ(DuxPopupNotice obj) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                    }

                    @Override // X.InterfaceC2285111EPq
                    public final void LIZJ(DuxPopupNotice obj) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                        C0TTD c0ttd = this.LIZ;
                        if (c0ttd != null) {
                            c0ttd.onHide();
                        }
                    }

                    @Override // X.InterfaceC2285111EPq
                    public final void LIZLLL(DuxPopupNotice obj) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                        C0TTD c0ttd = this.LIZ;
                        if (c0ttd != null) {
                            c0ttd.onShow();
                        }
                    }
                });
                return new C0TT8(builder.build(), objectRef);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC1396420mKj getICreativeStyleToastService() {
        return new CreativeStyleToastServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC697670RIc getIStickPointService() {
        return new InterfaceC697670RIc() { // from class: X.0zSl
            @Override // X.InterfaceC697670RIc
            public final void LIZJ() {
                C1901160zSp c1901160zSp = C1901160zSp.LJI;
                c1901160zSp.LIZ = null;
                c1901160zSp.LIZIZ = null;
            }

            @Override // X.InterfaceC697670RIc
            public final boolean LIZ() {
                C1901160zSp c1901160zSp = C1901160zSp.LJI;
                List<AVMusic> list = c1901160zSp.LIZ;
                if (list == null || list.isEmpty() || c1901160zSp.LIZIZ == null) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC697670RIc
            public final void LJ(Context context) {
                C1879590yu2.LJI(context);
            }

            @Override // X.InterfaceC697670RIc
            public final void LJFF(C0TS8 c0ts8) {
                C1879590yu2.LJ(c0ts8);
            }

            @Override // X.InterfaceC697670RIc
            public final void LIZIZ(Context context, HashMap<String, String> map) {
                C1901160zSp c1901160zSp = C1901160zSp.LJI;
                String str = C1900810zSG.LIZ;
                C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                if (c1aohLJLJLLL != null) {
                    c1aohLJLJLLL.LJJJJJL().LIZIZ(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS260S0300000_37(c1901160zSp, context, (InterfaceC1901150zSo) null, 20), 41), new AConsumerS124S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(531), 41));
                }
            }

            @Override // X.InterfaceC697670RIc
            public final void LIZLLL(Context context, int i, String str, List<? extends MediaModel> videosInfo, String str2, InterfaceC1901150zSo interfaceC1901150zSo, int i2) {
                Intrinsics.checkNotNullParameter(videosInfo, "videosInfo");
                C1901110zSk.LIZIZ(context, i, videosInfo, interfaceC1901150zSo, i2, false);
            }

            @Override // X.InterfaceC697670RIc
            public final void LJI(Context context, int i, String str, List<? extends MediaModel> videosInfo, String str2, InterfaceC1901150zSo interfaceC1901150zSo, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(videosInfo, "videosInfo");
                C1901110zSk.LIZIZ(context, i, videosInfo, interfaceC1901150zSo, i2, z);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0TtD] */
    @Override // com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService
    public InterfaceC765020Tsv getIAVEnvApi() {
        if (this.sAPI == null) {
            synchronized (InterfaceC765020Tsv.class) {
                if (this.sAPI == null) {
                    this.sAPI = new C765060Tsz(ApplicationHolder.getApplication(), new InterfaceC765210TtE() { // from class: X.0TtD
                    });
                }
            }
        }
        return this.sAPI;
    }

    public static IAVInitialIzerConfigProviderService createIAVInitialIzerConfigProviderServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAVInitialIzerConfigProviderService.class, z);
        if (serviceFromMap != null) {
            return (IAVInitialIzerConfigProviderService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
