package com.ss.android.ugc.aweme.share.improve.action.delete;

import X.C0M60;
import X.C1067490dmC;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C1083510eC2;
import X.C1085550eFK;
import X.C1280360jJX;
import X.C1693080u3D;
import X.C16EO;
import X.C21629419e5;
import X.C21629519e6;
import X.C2272281Dq3;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC2238708j8;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.CommerceUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.improve.action.IDeleteAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReason;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageCommentStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DeleteActionDefaultImpl implements IDeleteAction {
    public static final String h = ChannelKey.delete.getValue();
    public static volatile DeleteActionDefaultImpl i;
    public Aweme a;
    public InterfaceC2238708j8<C21629419e5> b;
    public String c;
    public int d;
    public String e;
    public Bundle f;
    public boolean g;

    public static DeleteActionDefaultImpl LIZ() {
        if (i == null) {
            synchronized (DeleteActionDefaultImpl.class) {
                if (i == null) {
                    i = new DeleteActionDefaultImpl();
                }
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f11230c;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    public final Aweme LIZJ() {
        Aweme aweme = this.a;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final String LJ() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventType");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        if (!C2272281Dq3.LIZIZ.LJIIIIZZ(LIZJ())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859c0;
        }
        return R.drawable.__res_0x7f0859d4;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        IAccountUserService iAccountUserServiceUserService;
        User curUser;
        CommerceUserInfo commerceUserInfo;
        AwemeCommerceStruct commerceVideoAuthInfo;
        if (C21629519e6.LJJJJLL(LIZJ()) && (iAccountUserServiceUserService = AccountProxyService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (commerceUserInfo = curUser.getCommerceUserInfo()) != null && commerceUserInfo.isAdPartner() && (commerceVideoAuthInfo = LIZJ().getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo.getAuthStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        C0M60.LIZ(this, textView);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [X.0eFF] */
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, final SharePackage sharePackage) {
        String aid;
        String str;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!this.g) {
            Aweme aweme = LIZJ();
            String eventType = LJ();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (CommonAdDataBaseUtils.LJJIL(aweme)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.ShareActionHelperKt", "com.ss.android.ugc.aweme.share.improve.action.ShareActionHelperKt", "interceptAdxAd", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/String;)Z", ProfileManager.VERSION);
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f110288).show();
                return;
            }
            if (LIZJ().getAwemeType() == 13) {
                C1085550eFK.LIZIZ(context, LIZJ(), true);
            }
        } else if (C1085550eFK.LIZJ(context, LIZJ())) {
            return;
        }
        if (!C2272281Dq3.LIZIZ.LJIIIIZZ(LIZJ())) {
            if (C1693080u3D.LJIJ(LIZJ())) {
                i2 = R.string.__res_0x7f11b7ae;
            } else {
                i2 = R.string.__res_0x7f116616;
            }
            DuxToast.showText(context, context.getString(i2));
            return;
        }
        Aweme awemeLIZJ = LIZJ();
        String strLJ = LJ();
        Integer numValueOf = Integer.valueOf(this.d);
        String str2 = this.e;
        String string = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forwardPageType");
            str2 = null;
        }
        EventJsonBuilder eventJsonBuilderLIZ = C1085550eFK.LIZ(awemeLIZJ, strLJ, numValueOf, str2, this.g);
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        String strLJ2 = LJ();
        Aweme awemeLIZJ2 = LIZJ();
        if (awemeLIZJ2 != null) {
            aid = awemeLIZJ2.getAid();
        } else {
            aid = null;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context, strLJ2, aid);
        c1067490dmC.getClass();
        C1068800doJ.LJI(eventJsonBuilderLIZ, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ));
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("share_video");
        mobClickObtain.setLabelName("delete");
        mobClickObtain.setValue(C16EO.LIZIZ(LIZJ()));
        mobClickObtain.setJsonObject(eventJsonBuilderLIZ.build());
        MobClickHelper.onEvent(mobClickObtain);
        Bundle bundle = this.f;
        if (bundle != null) {
            string = bundle.getString("tab_name", "");
        }
        if (StringUtilsKt.isNonNullOrEmpty(string)) {
            Bundle bundle2 = this.f;
            Intrinsics.checkNotNull(bundle2);
            eventJsonBuilderLIZ.addValuePair("tab_name", bundle2.getString("tab_name", ""));
        }
        eventJsonBuilderLIZ.addValuePair("aweme_type", Integer.valueOf(LIZJ().getAwemeType()));
        if (LIZJ().isStory()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventJsonBuilderLIZ.addValuePair("is_story", str);
        eventJsonBuilderLIZ.addValuePair("category_da", LIZJ().categoryDa);
        eventJsonBuilderLIZ.addValuePair("group_id", LIZJ().getAid());
        eventJsonBuilderLIZ.addValuePair("is_meteormode", Integer.valueOf(sharePackage.getExtras().getInt("is_meteormode", 0)));
        eventJsonBuilderLIZ.addValuePair("enter_method", sharePackage.getExtras().getString("enter_method"));
        eventJsonBuilderLIZ.addValuePair("click_time", Long.valueOf(System.currentTimeMillis() / 1000));
        eventJsonBuilderLIZ.addValuePair("user_id", LIZJ().getAuthorUid());
        eventJsonBuilderLIZ.addValuePair("is_from_ad_auth", Integer.valueOf(ObjectExtKt.toInt(LIZJ().isFromAdAuth)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_delete_video", eventJsonBuilderLIZ.build(), "com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl", "com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        C1085550eFK.LIZLLL(C1280360jJX.LIZIZ(context), LJ(), LIZJ(), new InterfaceC2238708j8() { // from class: X.0eFF
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2238708j8
            public final void onInternalEvent(C21629419e5 c21629419e5) {
                String string2;
                String str3;
                InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.a.b;
                String str4 = null;
                if (interfaceC2238708j8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    interfaceC2238708j8 = null;
                }
                interfaceC2238708j8.onInternalEvent(c21629419e5);
                if (c21629419e5.LIZ == 2) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.LJ());
                    eventMapBuilderNewBuilder2.appendParam("group_id", this.a.LIZJ().getAid());
                    eventMapBuilderNewBuilder2.appendParam("author_id", this.a.LIZJ().getAuthorUid());
                    Bundle bundle3 = this.a.f;
                    if (bundle3 != null) {
                        string2 = bundle3.getString("tab_name", "");
                    } else {
                        string2 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("tab_name", string2);
                    eventMapBuilderNewBuilder2.appendParam("aweme_type", this.a.LIZJ().getAwemeType());
                    String str5 = "0";
                    if (!this.a.LIZJ().isStory()) {
                        str3 = "0";
                    } else {
                        str3 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder2.appendParam("is_story", str3);
                    eventMapBuilderNewBuilder2.appendParam("privacy_status", PrivacyPermissionService.LIZIZ.LJI(this.a.LIZJ()));
                    eventMapBuilderNewBuilder2.appendParam(C1093580eSH.LIZIZ.LJFF().LJI(this.a.LIZJ()));
                    eventMapBuilderNewBuilder2.appendParam("category_da", this.a.LIZJ().categoryDa);
                    eventMapBuilderNewBuilder2.appendParam("moment_type", C21629519e6.LJI(this.a.LIZJ()));
                    eventMapBuilderNewBuilder2.appendParam("is_meteormode", sharePackage.getExtras().getInt("is_meteormode", 0));
                    ImageCommentStruct imageCommentStruct = this.a.LIZJ().imageComment;
                    if (imageCommentStruct != null) {
                        str4 = imageCommentStruct.commentId;
                    }
                    eventMapBuilderNewBuilder2.appendParam("is_comment_share", StringUtilsKt.isNonNullOrEmpty(str4) ? 1 : 0);
                    ImageCommentStruct imageComemntStruct = this.a.LIZJ().getImageComemntStruct();
                    int i3 = 1;
                    if (imageComemntStruct != null && imageComemntStruct.commentType == 0) {
                        str5 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder2.appendParam("incl_picture", str5);
                    if (!C0LPM.LIZIZ(this.a.LIZJ()) && !this.a.LIZJ().isStory()) {
                        i3 = 0;
                    }
                    eventMapBuilderNewBuilder2.appendParam("is_fast_shoot", i3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_delete_video", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl", "com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl$execute$wrappedListener$1", "onInternalEvent", "(Lcom/ss/android/ugc/aweme/feed/event/VideoEvent;)V", "0");
                    try {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = (T) 0;
                        }
                        callScope.getCallResult();
                        LocalVideoPlayerManager.LIZLLL().LJIIIZ(CacheDeleteReason.OUTER_DELETE_AWEME, this.a.LIZJ());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.act1.del3.DeleteActionDefaultImpl$execute$wrappedListener$1", "onInternalEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (C1693080u3D.LJIJ(this.a.LIZJ())) {
                        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder3.appendParam("is_in_video_delete", ProfileManager.VERSION);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_livevip_vipvideo_delete_success", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl", "com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl$execute$wrappedListener$1", "onInternalEvent", "(Lcom/ss/android/ugc/aweme/feed/event/VideoEvent;)V", "0");
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.improve.action.IDeleteAction
    public final void LJFF(Aweme aweme, InterfaceC2238708j8<C21629419e5> listener, String eventType, int i2, String forwardPageType, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(forwardPageType, "forwardPageType");
        this.a = aweme;
        this.b = listener;
        this.c = eventType;
        this.d = i2;
        this.e = forwardPageType;
        this.f = bundle;
        this.g = z;
    }
}
