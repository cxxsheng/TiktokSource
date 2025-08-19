package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.C0QZT;
import X.C0SM6;
import X.C0U8H;
import X.C0UCE;
import X.C0UCF;
import X.C0UCM;
import X.C0UD0;
import X.C0XNL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC419010GOi;
import X.InterfaceC756270Teo;
import X.InterfaceC771270U7e;
import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SlotEditDefaultBottomTab implements C0QZT {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final Activity a;
    public final ObjectContainer b;
    public View c;
    public View d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13462m;

    @Override // X.C0QZT
    public final void onDestroy() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "slotEditApi", "getSlotEditApi()Lcom/ss/android/ugc/aweme/tools/infini/slotedit/SlotEditApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "imShareApi", "getImShareApi()Lcom/ss/android/ugc/aweme/tools/infini/im/InfiniIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "oneClickFilmSlideApi", "getOneClickFilmSlideApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/OneClickFilmSlideApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(SlotEditDefaultBottomTab.class, "infiniMusicPanelComponentApi", "getInfiniMusicPanelComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // X.C0QZT
    public final void oy0(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ckq);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cks);
        View view2 = this.c;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditDefaultBottomTab$onViewCreated$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, SlotEditDefaultBottomTab$onViewCreated$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(SlotEditDefaultBottomTab$onViewCreated$1 slotEditDefaultBottomTab$onViewCreated$1, View view3) {
                    SlotEditDefaultBottomTab slotEditDefaultBottomTab = slotEditDefaultBottomTab$onViewCreated$1.a;
                    C0UCE c0uce = (C0UCE) slotEditDefaultBottomTab.e.getValue(slotEditDefaultBottomTab, SlotEditDefaultBottomTab.n[0]);
                    if (c0uce != null) {
                        c0uce.hidePanel();
                    }
                    String simpleName = null;
                    if (ToolThemeVideoSupportTemplate.LIZ()) {
                        SlotEditDefaultBottomTab slotEditDefaultBottomTab2 = slotEditDefaultBottomTab$onViewCreated$1.a;
                        Object objLJII = slotEditDefaultBottomTab2.b.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC771270U7e.class, new ALambdaS902S0100000_18(slotEditDefaultBottomTab2, 771));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(slotEditDefaultBottomTab$onViewCreated$1.toString());
                            sb.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.slotedit.SlotEditDefaultBottomTab$onViewCreated$1", "com_ss_android_ugc_aweme_tools_infini_slotedit_SlotEditDefaultBottomTab$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view3 = this.d;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS46S0100000_9(this, 55));
        }
    }

    @Override // X.C0QZT
    public final ViewGroup qg(LayoutInflater inflater, ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e3d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public SlotEditDefaultBottomTab(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        this.e = C680170QfM.LIZIZ(diContainer, C0UCE.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC756270Teo.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0UCF.class);
        this.k = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0UD0.class);
        this.f13462m = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
    }
}
