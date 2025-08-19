package com.ss.android.ugc.aweme.favorites.auto_group;

import X.C03LM;
import X.C09H3;
import X.C0MC9;
import X.C10HF;
import X.C368701Oo;
import X.C782160UfT;
import X.InterfaceC1651606Rz;
import X.InterfaceC19259010Gb;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS106S0100000_19;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FavoriteFansLikeAB;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class CollectionRecommendFoldersContainerViewHolder extends RecyclerView.ViewHolder implements InterfaceC19259010Gb {
    public final DuxTextView a;
    public final DuxImageView b;
    public final RecyclerView c;
    public final DuxImageView d;
    public C782160UfT e;
    public InterfaceC1651606Rz f;
    public C10HF g;
    public int h;
    public final Lazy i;
    public List<C0MC9> j;

    @Override // X.InterfaceC19259010Gb
    public final void LIZ(boolean z) {
        C10HF c10hf;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && (c10hf = this.g) != null) {
            c10hf.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionRecommendFoldersContainerViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_e_res_0x7f0a2c6b);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wpn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vlj);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_w_res_0x7f0a2c7e);
        this.h = -1;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(ReportExperiment.MASK_REPORT));
    }

    public final void h2(int i, Fragment fragment) {
        User curUser;
        String uid;
        MutableLiveData<List<C0MC9>> mutableLiveData;
        this.c.setAdapter((RecyclerView.Adapter) this.i.getValue());
        if (fragment != null) {
            C782160UfT c782160UfT = (C782160UfT) ViewModelProviders.of(fragment).get(C782160UfT.class);
            this.e = c782160UfT;
            if (c782160UfT != null && (mutableLiveData = c782160UfT.e) != null) {
                mutableLiveData.observe(fragment, new C03LM(new ALambdaS922S0100000_38(this, 296)));
            }
        }
        C782160UfT c782160UfT2 = this.e;
        if (c782160UfT2 != null && (curUser = AccountProxyService.get().userService().getCurUser()) != null && (uid = curUser.getUid()) != null && uid.length() != 0 && (!StringsKt__StringsKt.isBlank(uid))) {
            c782160UfT2.g = true;
            Lazy lazy = RecommendCollectionFolderContainerRepository.LIZ;
            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), new C368701Oo(FavoriteFansLikeAB.LIZIZ));
            Intrinsics.checkNotNullParameter(uid, "uid");
            Disposable disposableSubscribe = C09H3.LIZIZ(((IRecommendCollectionFolderService) RecommendCollectionFolderContainerRepository.LIZ.getValue()).getRecommendCollectionFolder(uid, 0, json)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(c782160UfT2, 447), 125), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(c782160UfT2, 448), 125));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            c782160UfT2.Yk1(disposableSubscribe);
        }
        this.h = i;
        this.b.setContentDescription("关闭猜你想创建");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS41S0100000_3(this, 325));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new View.OnClickListener() { // from class: X.04gZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1203604gZ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1203604gZ viewOnClickListenerC1203604gZ, View view) {
                String simpleName;
                viewOnClickListenerC1203604gZ.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1203604gZ.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.auto_group.CollectionRecommendFoldersContainerViewHolder$bind$3", "com_ss_android_ugc_aweme_favorites_auto_group_CollectionRecommendFoldersContainerViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            DuxTextView duxTextView = this.a;
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            DuxImageView ivCollectFolderIcon = this.d;
            Intrinsics.checkNotNullExpressionValue(ivCollectFolderIcon, "ivCollectFolderIcon");
            IndicatorExternalsKt.LIZ(ivCollectFolderIcon, ProfileLargeFontModeUtil.LJIIZILJ(20));
            PandaViewUtils.LJIILIIL(this.d, ProfileLargeFontModeUtil.LJIIZILJ(20));
            DuxImageView ivClose = this.b;
            Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
            IndicatorExternalsKt.LIZ(ivClose, ProfileLargeFontModeUtil.LJIIZILJ(16));
            PandaViewUtils.LJIILIIL(this.b, ProfileLargeFontModeUtil.LJIIZILJ(16));
        }
        if (TiktokSkinHelper.isNightMode()) {
            this.d.setColorFilter(-1);
            this.d.setAlpha(0.5f);
            this.b.setColorFilter(-1);
            this.b.setAlpha(0.5f);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setVisibility(4);
    }
}
