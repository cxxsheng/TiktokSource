package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AnonymousClass0701;
import X.C05F3;
import X.C07JX;
import X.C1621630sBy;
import X.C1704906fE;
import X.C1883507Je;
import X.C1883907Ji;
import X.C1889607Ln;
import X.C1889807Lp;
import X.C1892320zEZ;
import X.C274780Aj3;
import X.C363201Ml;
import X.InterfaceC1784806s7;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraLinkerRoomTagView;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MultiCameraBasicInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class PortraitHorizontalLinkedCameraPanel extends MiddlewareRoomRecyclableWidget {
    public ViewPager a;
    public LivePagerSlidingTabStrip b;
    public ImageView c;
    public View d;
    public HSImageView e;
    public View f;
    public MultiCameraLinkerRoomTagView g;
    public final CompositeDisposable h = new CompositeDisposable();
    public C1889607Ln i;
    public boolean j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f43;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.h.clear();
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView = this.g;
        if (multiCameraLinkerRoomTagView != null) {
            multiCameraLinkerRoomTagView.i.clear();
        }
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            viewPager.clearOnPageChangeListeners();
        }
        this.j = false;
    }

    public final void Ig() {
        C1889607Ln c1889607Ln = this.i;
        if (c1889607Ln != null && c1889607Ln.getCount() > 1) {
            LivePagerSlidingTabStrip livePagerSlidingTabStrip = this.b;
            if (livePagerSlidingTabStrip != null) {
                UtilityKotlinExtentionsKt.LJIL(livePagerSlidingTabStrip);
            }
            MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView = this.g;
            if (multiCameraLinkerRoomTagView != null) {
                UtilityKotlinExtentionsKt.LJIJI(multiCameraLinkerRoomTagView);
                return;
            }
            return;
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = this.b;
        if (livePagerSlidingTabStrip2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(livePagerSlidingTabStrip2);
        }
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView2 = this.g;
        if (multiCameraLinkerRoomTagView2 != null) {
            UtilityKotlinExtentionsKt.LJIL(multiCameraLinkerRoomTagView2);
        }
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView3 = this.g;
        if (multiCameraLinkerRoomTagView3 == null) {
            return;
        }
        multiCameraLinkerRoomTagView3.LIZIZ(this.dataCenter, MultiCameraLinkerRoomTagView.Location.PANEL);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            C1704906fE.LJIIIIZZ().LIZ();
            MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            multiTabManagerImpl.LIZIZ(contentView, newConfig);
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (LivePagerSlidingTabStrip) findViewById(R.id.zvu);
        this.a = (ViewPager) findViewById(R.id.viewpager);
        this.c = (ImageView) findViewById(R.id.jb1);
        this.d = findViewById(R.id.s2x);
        this.e = (HSImageView) findViewById(R.id.s1s);
        this.f = findViewById(R.id.o2i);
        this.g = (MultiCameraLinkerRoomTagView) findViewById(R.id.zzv);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Resources.NotFoundException {
        Object obj;
        boolean zBooleanValue;
        MultiCameraBasicInfo multiCameraBasicInfo;
        IImageModel background;
        String panelBgColor;
        List<C1889807Lp> list;
        String tabName;
        String str;
        List<C1889807Lp> list2;
        C1889807Lp c1889807Lp;
        ITabView.TabType tabType;
        IRoom iRoomLJ;
        int i;
        float f;
        GenericDraweeHierarchy hierarchy;
        Boolean bool;
        if (objArr != null && objArr.length != 0) {
            obj = objArr[0];
        } else {
            obj = null;
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LiveAccessibilityHelper.LIZIZ(this.c, C1621630sBy.LJJIII(R.string.__res_0x7f11a5bb), true);
        LiveAccessibilityHelper.LIZIZ(this.f, "关闭", true);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(C1883907Ji.LJ(dataCenter));
        if (episodeExtraInfoLIZ != null) {
            multiCameraBasicInfo = episodeExtraInfoLIZ.multiCameraBasicInfo;
        } else {
            multiCameraBasicInfo = null;
        }
        HSImageView hSImageView = this.e;
        if (hSImageView != null && (hierarchy = hSImageView.getHierarchy()) != null) {
            hierarchy.setActualImageScaleType(new ScalingUtils.AbstractScaleType() { // from class: X.07K6
                @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
                public final void getTransformImpl(Matrix matrix, Rect rect, int i2, int i3, float f2, float f3, float f4, float f5) {
                    if (rect == null) {
                        return;
                    }
                    float fLJJI = C1621630sBy.LJJI() / i3;
                    float f6 = i2;
                    float fLJJI2 = C1621630sBy.LJJI() / f6;
                    if (fLJJI > fLJJI2) {
                        float f7 = f6 * fLJJI;
                        float fWidth = rect.left + ((rect.width() - f7) * 0.5f);
                        float fHeight = (rect.top + (rect.height() - f7)) * 0.5f;
                        if (matrix != null) {
                            matrix.setScale(fLJJI, fLJJI);
                            matrix.postTranslate(fWidth + 0.5f, fHeight + 0.5f);
                            return;
                        }
                        return;
                    }
                    float f8 = f6 * fLJJI2;
                    float fWidth2 = rect.left + ((rect.width() - f8) * 0.5f);
                    float fHeight2 = (rect.top + (rect.height() - f8)) * 0.5f;
                    if (matrix == null) {
                        return;
                    }
                    matrix.setScale(fLJJI2, fLJJI2);
                    matrix.postTranslate(fWidth2 + 0.5f, fHeight2 + 0.5f);
                }
            });
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        IRoom iRoomLJ2 = C1883907Ji.LJ(dataCenter2);
        IEpisodeExtraInfo episodeExtra = iRoomLJ2.getEpisodeExtra();
        if ((episodeExtra == null || (background = episodeExtra.getBackground()) == null) && (background = iRoomLJ2.getBackground()) == null) {
            IBaseUser owner = iRoomLJ2.getOwner();
            if (owner != null) {
                background = owner.getAvatarMedium();
            } else {
                background = null;
            }
            this.j = true;
        }
        if (background != null && background.isValid()) {
            ImageLoader.LJIIIZ(this.e, background, new LiveBlurProcessor(5));
        }
        if (multiCameraBasicInfo == null || (panelBgColor = multiCameraBasicInfo.getPanelBgColor()) == null) {
            panelBgColor = "000000";
        }
        int iLIZ = C363201Ml.LIZ(panelBgColor);
        View view = this.d;
        if (view != null) {
            if (this.j) {
                f = 153.0f;
            } else {
                f = 76.5f;
            }
            C1892320zEZ c1892320zEZ = new C1892320zEZ(ColorUtils.setAlphaComponent(iLIZ, (int) f));
            float f2 = 12;
            c1892320zEZ.setRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2)});
            view.setBackground(c1892320zEZ);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 872)));
        }
        View view2 = this.f;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04f3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1194204f3.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1194204f3 viewOnClickListenerC1194204f3, View view3) {
                    String simpleName;
                    viewOnClickListenerC1194204f3.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1194204f3.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.PortraitHorizontalLinkedCameraPanel$onLoad$3", "com_bytedance_android_livesdk_vscore_impl_component_multicamera_linkedroom_PortraitHorizontalLinkedCameraPanel$onLoad$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view3 = this.f;
        if (view3 != null) {
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            if (C1883907Ji.LIZJ(C1883907Ji.LJ(dataCenter3))) {
                i = 153;
            } else {
                i = 138;
            }
            LayoutParamExtensionsKt.LJIIJ(view3, UtilityKotlinExtentionsKt.LJIIJ(i));
        }
        View view4 = this.contentView;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 873)));
        }
        DataCenter dataCenter4 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
        C1889607Ln c1889607Ln = new C1889607Ln(dataCenter4, ITabView.Scene.SCENE_PORTRAIT_HORIZONTAL, new ALambdaS834S0100000_3(this, 380));
        this.i = c1889607Ln;
        c1889607Ln.LJJIFFI();
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            viewPager.setAdapter(this.i);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip = this.b;
        if (livePagerSlidingTabStrip != null) {
            livePagerSlidingTabStrip.setViewPager(this.a);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = this.b;
        if (livePagerSlidingTabStrip2 != null) {
            livePagerSlidingTabStrip2.setTabTextSelectColor(ColorStateList.valueOf(-1));
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = this.b;
        if (livePagerSlidingTabStrip3 != null) {
            livePagerSlidingTabStrip3.setIndicatorBottomMargin(UtilityKotlinExtentionsKt.LJIIJ(3));
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip4 = this.b;
        if (livePagerSlidingTabStrip4 != null) {
            livePagerSlidingTabStrip4.setTextSelectedStyle(1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip5 = this.b;
        if (livePagerSlidingTabStrip5 != null) {
            livePagerSlidingTabStrip5.setTypeface(null, 0);
        }
        Ig();
        MultiCameraLinkerRoomTagView multiCameraLinkerRoomTagView = this.g;
        if (multiCameraLinkerRoomTagView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(multiCameraLinkerRoomTagView, new ACListenerS41S0100000_3(this, 220));
        }
        C1889607Ln c1889607Ln2 = this.i;
        if (c1889607Ln2 != null && (list = c1889607Ln2.d) != null && ((ArrayList) list).size() > 0) {
            HashMap map = new HashMap();
            DataCenter dataCenter5 = this.dataCenter;
            if (dataCenter5 != null && (iRoomLJ = C1883907Ji.LJ(dataCenter5)) != null) {
                map.putAll(VSRoomLog.LJJIL.buildVSRoomLog(iRoomLJ).LIZIZ());
            }
            C1889607Ln c1889607Ln3 = this.i;
            if (c1889607Ln3 == null || (list2 = c1889607Ln3.d) == null || (c1889807Lp = (C1889807Lp) ((ArrayList) list2).get(0)) == null || (tabType = c1889807Lp.LIZ) == null || (tabName = tabType.getTabName()) == null) {
                tabName = "";
            }
            map.put("tab_name", tabName);
            if (zBooleanValue) {
                str = "click";
            } else {
                str = "auto";
            }
            map.put("action_type", str);
            Map<String, String> mapLIZ = C1883507Je.LIZ(this.dataCenter);
            if (mapLIZ != null) {
                map.putAll(mapLIZ);
            }
            AnonymousClass0701.LJIIJJI().sendLog("livesdk_relevant_live_panel_show", map, C274780Aj3.class, Room.class);
            ViewPager viewPager2 = this.a;
            if (viewPager2 != null) {
                TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.07Jy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1889607Ln c1889607Ln4;
                        if (this.a.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && (c1889607Ln4 = this.a.i) != null) {
                            c1889607Ln4.onPageSelected(0);
                        }
                    }
                });
            }
        }
        ViewPager viewPager3 = this.a;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.07Ju
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i2) {
                    C1889607Ln c1889607Ln4;
                    List<C1889807Lp> list3;
                    String tabName2;
                    List<C1889807Lp> list4;
                    C1889807Lp c1889807Lp2;
                    ITabView.TabType tabType2;
                    if (i2 >= 0 && (c1889607Ln4 = this.a.i) != null && (list3 = c1889607Ln4.d) != null && i2 < ((ArrayList) list3).size()) {
                        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                        C1889607Ln c1889607Ln5 = this.a.i;
                        if (c1889607Ln5 == null || (list4 = c1889607Ln5.d) == null || (c1889807Lp2 = (C1889807Lp) ((ArrayList) list4).get(i2)) == null || (tabType2 = c1889807Lp2.LIZ) == null || (tabName2 = tabType2.getTabName()) == null) {
                            tabName2 = "";
                        }
                        interfaceC18484075rLJIIJJI.sendLog("livesdk_relevant_live_panel_tab_change", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", tabName2)), new Object[0]);
                    }
                    C1889607Ln c1889607Ln6 = this.a.i;
                    if (c1889607Ln6 != null) {
                        c1889607Ln6.onPageSelected(i2);
                    }
                }
            });
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.dataCenter);
        if (interfaceC1784806s7LIZ != null) {
            RxUtilKt.LIZIZ(interfaceC1784806s7LIZ.bE().onEvent().subscribe(new AConsumerS91S0100000_3(this, 564)), this.h);
        }
    }
}
