package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm;

import X.AbstractC1068610do0;
import X.C0LNP;
import X.C1028470clG;
import X.C1068580dnx;
import X.C1068800doJ;
import X.C1069460dpN;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1082900eB3;
import X.C1305704x2;
import X.C21629419e5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1068150dnG;
import X.InterfaceC1068720doB;
import X.InterfaceC2238708j8;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.SharePresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.ui.UnFavouritesDialog;
import com.ss.android.ugc.aweme.feed.DeleteDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.feed.utils.FeedShareUtilKt;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class SharePresenter extends AbstractC1068610do0 implements InterfaceC2238708j8<C21629419e5>, InterfaceC1068720doB {
    public View i;
    public DuxTextView j;
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24(this, 41), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1069460dpN.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 43), null);

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7743m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 42), null);
    public ItemDeletePresenter n;

    @Override // X.AbstractC1077990e38
    public final boolean LJJIIJ() {
        return true;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        LJJJJJL();
        ((C1071660dsv) this.f7743m.getValue()).r.LJFF(getOwner(), new C1305704x2(new ALambdaS908S0100000_24(this, 27)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewLJJII = LJJII(R.id.prq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJII, new ACListenerS16S0200000_2(viewLJJII, this, 228));
        this.i = viewLJJII;
        LJJII(R.id.kcj);
        this.j = (DuxTextView) LJJII(R.id._2_6_res_0x7f0abde6);
        ItemDeletePresenter itemDeletePresenter = new ItemDeletePresenter();
        this.n = itemDeletePresenter;
        itemDeletePresenter.bindModel(new C1068580dnx());
        ItemDeletePresenter itemDeletePresenter2 = this.n;
        if (itemDeletePresenter2 != null) {
            itemDeletePresenter2.LJJ(this);
        }
    }

    public final void LJJJJIZL() {
        final SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        final Aweme awemeLJJJI = LJJJI();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1028470clG.LIZ(eventMapBuilderNewBuilder, awemeLJJJI, "click_more_button", slidesDetailParamsLJJIJL.getEventType(), true);
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.SharePresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.SharePresenter", "mobShareClick", "(Lcom/bytedance/ies/ugc/aweme/photos/model/SlidesDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        ((C1069460dpN) this.l.getValue()).e.setValue(Unit.INSTANCE);
        LJJJJ("click_share_button", new AccountProxyService.OnLoginCallback() { // from class: X.0doC
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                Bundle bundleLJJJJI;
                SharePresenter sharePresenter = this.a;
                SlidesDetailParams slidesDetailParams = slidesDetailParamsLJJIJL;
                Aweme aweme = awemeLJJJI;
                FragmentActivity fragmentActivityLJIIJ = CommonUtilsKt.LJIIJ(sharePresenter.getContext());
                if (!fragmentActivityLJIIJ.isFinishing()) {
                    if (C16EO.LJJJJJL(aweme) && aweme.isProhibited()) {
                        DeleteDialog deleteDialog = new DeleteDialog(fragmentActivityLJIIJ, sharePresenter, slidesDetailParams.getEventType(), slidesDetailParams.getPageType(), 0, new C1068920doV().LIZ);
                        deleteDialog.setAweme(aweme);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(deleteDialog);
                    } else {
                        if (C1339000kq7.LIZJ(aweme, slidesDetailParams.getEventType())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new UnFavouritesDialog(fragmentActivityLJIIJ, aweme, slidesDetailParams.getEventType(), 0));
                            return;
                        }
                        boolean zLIZ = FeedShareUtilKt.LIZ(aweme);
                        if (!zLIZ || !C1390260mAn.LJIIIIZZ(C1390260mAn.LJI(aweme))) {
                            bundleLJJJJI = sharePresenter.LJJJJI(slidesDetailParams);
                        } else {
                            bundleLJJJJI = sharePresenter.LJJJJI(slidesDetailParams);
                        }
                        ShareService shareService = ShareProxyService.shareService();
                        LifecycleOwner lifecycleOwnerLJJJ = sharePresenter.LJJJ();
                        Intrinsics.checkNotNull(lifecycleOwnerLJJJ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                        shareService.shareAweme(fragmentActivityLJIIJ, (Fragment) lifecycleOwnerLJJJ, aweme, zLIZ, sharePresenter, bundleLJJJJI);
                    }
                }
            }
        });
    }

    public final void LJJJJJL() {
        Long lValueOf;
        DuxTextView duxTextView = this.j;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            duxTextView = null;
        }
        AwemeStatistics statistics = LJJJI().getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getShareCount());
        } else {
            lValueOf = null;
        }
        duxTextView.setText(CommonUtilsKt.LJFF(lValueOf, new ALambdaS855S0100000_24(this, 44)));
        View view = this.i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClick");
            view = null;
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
        } else {
            duxTextView2 = duxTextView3;
        }
        objArr[0] = duxTextView2.getText();
        view.setContentDescription(context.getString(R.string.__res_0x7f118050, objArr));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
        Long shareCount;
        if (iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getAid() != null && TextUtils.equals(iMFakeWriteAwemeShareCountEvent.getAid(), LJJJI().getAid()) && (shareCount = iMFakeWriteAwemeShareCountEvent.getShareCount()) != null) {
            long jLongValue = shareCount.longValue() + iMFakeWriteAwemeShareCountEvent.getAddCount();
            AwemeStatistics statistics = LJJJI().getStatistics();
            if (statistics != null) {
                statistics.setShareCount(jLongValue);
            }
            LJJJJJL();
        }
    }

    public final Bundle LJJJJI(SlidesDetailParams slidesDetailParams) {
        Bundle bundle = new Bundle();
        bundle.putString("event_type", slidesDetailParams.getEventType());
        bundle.putString("enter_method", "click_share_button");
        bundle.putInt("share_aweme_dialog_style", 0);
        bundle.putInt("page_type", slidesDetailParams.getPageType());
        bundle.putString("from", slidesDetailParams.getEventType());
        bundle.putInt("pic_location", LJJIZ().LIZLLL);
        InterfaceC1067450dm8 interfaceC1067450dm8LJJIL = LJJIL();
        if (interfaceC1067450dm8LJJIL != null) {
            C1082900eB3.LIZIZ(bundle, interfaceC1067450dm8LJJIL);
        }
        return bundle;
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        ItemDeletePresenter itemDeletePresenter;
        if (c21629419e5 != null && 2 == c21629419e5.LIZ) {
            Object obj = c21629419e5.LIZIZ;
            if (obj instanceof DeleteItemParam) {
                DeleteItemParam deleteItemParam = (DeleteItemParam) obj;
                String aid = deleteItemParam.LIZJ().getAid();
                if (aid != null && (itemDeletePresenter = this.n) != null) {
                    itemDeletePresenter.sendRequest(aid, deleteItemParam.LIZLLL());
                    return;
                }
                return;
            }
            if (obj instanceof Aweme) {
                ItemDeletePresenter itemDeletePresenter2 = this.n;
                if (itemDeletePresenter2 != null) {
                    itemDeletePresenter2.sendRequest(((Aweme) obj).getAid());
                    return;
                }
                return;
            }
            ItemDeletePresenter itemDeletePresenter3 = this.n;
            if (itemDeletePresenter3 == null) {
                return;
            }
            itemDeletePresenter3.sendRequest(LJJJI().getAid());
        }
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getContext(), "删除失败", null, null, 0, false, null, false, 252, null);
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
        String str2;
        C21629419e5 c21629419e5 = new C21629419e5(2, str);
        ItemDeletePresenter itemDeletePresenter = this.n;
        Aweme aweme = null;
        if (itemDeletePresenter != null) {
            str2 = itemDeletePresenter.a;
        } else {
            str2 = null;
        }
        c21629419e5.LJIILIIL = str2;
        if (itemDeletePresenter != null) {
            aweme = itemDeletePresenter.b;
        }
        c21629419e5.LJIILJJIL = aweme;
        EventBusWrapper.post(c21629419e5);
        Activity previousActivity = ActivityStack.getPreviousActivity();
        ((C1071640dst) this.k.getValue()).Yk1(str);
        if (c0lnp != null) {
            c0lnp.LIZ(previousActivity);
        }
    }
}
