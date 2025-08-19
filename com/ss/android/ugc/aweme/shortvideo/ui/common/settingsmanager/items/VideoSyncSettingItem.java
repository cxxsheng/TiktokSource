package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.AbstractC777520UVf;
import X.C0T53;
import X.C0T54;
import X.C0T58;
import X.C0T8Y;
import X.C0TA2;
import X.C0TA9;
import X.C0TAB;
import X.C0TAC;
import X.C0TAI;
import X.C0TAP;
import X.C0TBR;
import X.C0TDI;
import X.C0TEN;
import X.C0UKD;
import X.C1432005cJ;
import X.C512190Jw6;
import X.C694510R5y;
import X.C718210Rzc;
import X.C747000TBv;
import X.C747190TCo;
import X.InterfaceC1432105cK;
import Y.ACListenerS55S0100000_18;
import Y.AObjectS288S0100000_18;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.BeautyMeImagesSyncMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.widgets.ExtendedCommonItemView;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoSyncSettingItem extends BasePublishSettingItem<C0TAP> implements C0TAP {
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public Map<String, ? extends AbstractC777520UVf<Boolean>> LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public final C0TA9 LJIJI;
    public final VideoSyncSettingItem LJIJJ;
    public final C0T8Y LJIJJLI;
    public final C0TAI LJIL;
    public final MutableLiveData<Integer> LJJ;

    @Override // X.C0TAP
    public final void j3() {
    }

    @Override // X.C0TAP
    public final MutableLiveData<Integer> LIZ() {
        return this.LJJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIJJLI;
    }

    public final ExtendedCommonItemView LJJIIJ() {
        return (ExtendedCommonItemView) this.LJIIJJI.getValue();
    }

    public final boolean LJJIII() {
        C0TAB c0tab;
        MutableLiveData mutableLiveDataLJIIJ;
        if ((!this.LJIILLIIL && !this.LJIIZILJ) || (c0tab = (C0TAB) this.LJIILJJIL.getValue()) == null || (mutableLiveDataLJIIJ = c0tab.LJIIJ()) == null || !Intrinsics.areEqual(mutableLiveDataLJIIJ.getValue(), Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    public final void LJJIIJZLJL() {
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        if (LJJIII()) {
            List<C1432005cJ> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty()) {
                Iterator<T> it = listEmptyList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    it.next().getClass();
                    if (Intrinsics.areEqual((Object) null, "xigua")) {
                        VideoSyncMob.LJI(baseShortVideoContextLIZ);
                        break;
                    }
                }
            }
            Iterator<T> it2 = listEmptyList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                it2.next().getClass();
                if (Intrinsics.areEqual((Object) null, "beauty_me")) {
                    BeautyMeImagesSyncMob.LIZIZ(false, false);
                    break;
                }
            }
            LJJIIJ().setVisibility(0);
            LJJIIJ().setExtendItems(listEmptyList);
            ExtendedCommonItemView extendedCommonItemViewLJJIIJ = LJJIIJ();
            XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
            FragmentActivity activity = this.LIZIZ.getActivity();
            xiguaVideoSyncHelper.getClass();
            extendedCommonItemViewLJJIIJ.LJIILJJIL(R.drawable.__res_0x7f08345e, XiguaVideoSyncHelper.LIZJ(activity, baseShortVideoContextLIZ));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIIJ(), new ACListenerS55S0100000_18(this, 17));
            LJJIIJ().setOnExtendItemSelectStateChangeListener(new InterfaceC1432105cK(this) { // from class: X.0TAD
            });
            LJJIIJ().setVisibility(0);
            LJJII();
            return;
        }
        LJJIIJ().setExtendItems(CollectionsKt__CollectionsKt.emptyList());
        LJJIIJ().setVisibility(8);
        LJJIFFI();
    }

    @Override // X.C0TAP
    public final void LIZIZ(boolean z) {
        if (z) {
            LJJIFFI();
        } else {
            if (!LJJIII()) {
                return;
            }
            LJJII();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0T8Y] */
    public VideoSyncSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 280));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 277));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 279));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 281));
        this.LJIILL = MapsKt__MapsKt.emptyMap();
        this.LJIJ = true;
        this.LJIJI = new C0TA9(PublishSettingName.VIDEO_SYNC, C0TBR.LIZLLL);
        this.LJIJJ = this;
        this.LJIJJLI = new SettingUseDataMonitor() { // from class: X.0T8Y
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z;
                String str;
                boolean zIsOpenSync = VideoSyncModel.INSTANCE.isOpenSync();
                this.LIZLLL.getClass();
                if (!zIsOpenSync) {
                    z = false;
                } else {
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (zIsOpenSync) {
                    str = "xigua";
                } else {
                    str = null;
                }
                return TuplesKt.to(boolValueOf, str);
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                if (!VideoSyncModel.INSTANCE.isOpenSync()) {
                    this.LIZLLL.getClass();
                    return false;
                }
                return true;
            }
        };
        this.LJIL = new C0TAI();
        this.LJJ = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        String str;
        Object next;
        C0TA2 c0ta2;
        MutableLiveData mutableLiveDataLJIIJ;
        C747190TCo publishAdvanceSettingManagerProxy;
        ShareContext shareContext;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        LJJIFFI();
        int i = C0UKD.LIZ;
        PublishData publishData = this.LIZ;
        new ALambdaS849S0100000_18(this, 278);
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        C747000TBv c747000TBv = this.LIZJ;
        synchronized (c747000TBv) {
            str = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAC.class);
                if (!(obj instanceof C0TAC)) {
                    obj = null;
                }
                C0TAC c0tac = (C0TAC) obj;
                if (c0tac == null) {
                    Iterator<T> it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAC) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C0TAC)) {
                        next = null;
                    }
                    c0tac = (C0TAC) next;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tac == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tac;
                    }
                    ((HashMap) map).put(C0TAC.class, c0ta2);
                    if (c0tac != null) {
                    }
                }
                C694510R5y c694510R5yLIZJ = c0tac.LIZJ();
                if (c694510R5yLIZJ != null) {
                    c694510R5yLIZJ.observe(pageLifecycleOwner, new AObjectS288S0100000_18(this, 21));
                }
            }
        }
        BaseShortVideoContext shortVideoContext = C718210Rzc.LIZ(this.LIZ);
        XiguaVideoSyncHelper.LIZ.getClass();
        XiguaVideoSyncHelper.LJ(shortVideoContext);
        boolean zLIZ = C0T58.LIZ(shortVideoContext);
        this.LJIILLIIL = zLIZ;
        if (zLIZ) {
            if (C0T54.LJ(this.LIZ) && (publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy()) != null) {
                BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
                MainBusinessContext mainBusinessContextLJIIJ = C0TEN.LJIIJ(this.LIZ);
                if (mainBusinessContextLJIIJ != null && (shareContext = mainBusinessContextLJIIJ.getShareContext()) != null) {
                    str = shareContext.mExtras;
                }
                publishAdvanceSettingManagerProxy.LJIIIIZZ(baseShortVideoContextLIZ, str);
            }
            XiguaVideoSyncHelper.LJIIJJI(shortVideoContext);
            if (C0T54.LIZLLL(this.LIZ)) {
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
                videoSyncModel.setOpenOriginal(false);
                videoSyncModel.setOpenExclusive(false);
                XiguaVideoSyncHelper.LJIIJ(shortVideoContext);
            }
        }
        this.LJJ.observe(pageLifecycleOwner, new C512190Jw6(new ALambdaS902S0100000_18(this, 363)));
        C0TAB c0tab = (C0TAB) this.LJIILJJIL.getValue();
        if (c0tab != null && (mutableLiveDataLJIIJ = c0tab.LJIIJ()) != null) {
            mutableLiveDataLJIIJ.observe(pageLifecycleOwner, new C512190Jw6(new ALambdaS902S0100000_18(this, 364)));
        }
        if (this.LIZ.getSupportSlideBigCover() && (this.LIZ.getBusinessType() instanceof C0T53)) {
            LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        LJJIIJZLJL();
        ExtendedCommonItemView extendedCommonItemViewLJJIIJ = LJJIIJ();
        if (position == DisplayPosition.PUBLISH_EXTEND_AREA) {
            i2 = 255;
        } else {
            i2 = 0;
        }
        extendedCommonItemViewLJJIIJ.setBackgroundAlpha(i2);
        return extendedCommonItemViewLJJIIJ;
    }
}
