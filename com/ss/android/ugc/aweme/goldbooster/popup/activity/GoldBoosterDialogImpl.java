package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C0WJ2;
import X.C0XO7;
import X.C1147210fqm;
import X.C1147230fqo;
import X.C1147260fqr;
import X.InterfaceC1147080fqZ;
import X.InterfaceC1147250fqq;
import X.InterfaceC851030XJy;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.GoldBoosterDialogImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ShortVideoTaskDummyServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.incentive_publish.new_sticker_challenge.detail.PublishPermissionDialogExt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GoldBoosterDialogImpl implements IGoldBoosterDialog {
    public static final C1147260fqr Companion = new Object() { // from class: X.0fqr
    };
    public long mCurrentTime;
    public C0WJ2 mDialogInfo;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public C0WJ2 getCurrentDialogInfo() {
        return this.mDialogInfo;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XO7] */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public C0XO7 getPublishPermissionDialogExtConfig() {
        return new InterfaceC851030XJy() { // from class: X.0XO7
            @Override // X.InterfaceC851030XJy
            public final void LIZ(Uri uri, DetailFeedRouter detailFeedRouter) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(detailFeedRouter, "detailFeedRouter");
                detailFeedRouter.componentExtension(PublishPermissionDialogExt.class);
            }
        };
    }

    private final String getCurrentPage() {
        Object obj;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            int iXP0 = iMFPageAbility.XP0();
            obj = ((HashMap) InterfaceC1147250fqq.LIZ).get(Integer.valueOf(iXP0));
        } else {
            obj = null;
        }
        return (String) obj;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobCloseEvent(DialogCloseWay closeWay, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(closeWay, "closeWay");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        String closeWay2 = closeWay.getValue();
        int value = dialogInfo.LIZ.getValue();
        String str = dialogInfo.LIZIZ;
        Intrinsics.checkNotNullParameter(closeWay2, "closeWay");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("close_way", closeWay2);
        eventMapBuilder.appendParam("pop_type", value);
        eventMapBuilder.appendParam("key", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_popup_close", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobCloseEvent", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobClickSuccessEvent(String str, String toPosition, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(toPosition, "toPosition");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LIZ(1, dialogInfo.LIZ.getValue(), null, str, toPosition, dialogInfo.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobResourceFailureEvent(String failureReason, String str, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LIZLLL(2, str, null, failureReason, dialogInfo.LIZ.getValue(), dialogInfo.LIZIZ, 4);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobResourceSuccessEvent(long j, String str, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LIZLLL(1, str, Long.valueOf(j), null, dialogInfo.LIZ.getValue(), dialogInfo.LIZIZ, 8);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobShowFailureEvent(String failureReason, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LJ(2, failureReason, null, getCurrentPage(), null, dialogInfo.LIZ.getValue(), dialogInfo.LIZIZ, z, 20);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobShowSuccessEvent(C0WJ2 dialogInfo, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        this.mDialogInfo = dialogInfo;
        long jValueOf = Long.valueOf(System.currentTimeMillis() - this.mCurrentTime);
        if (this.mCurrentTime == 0) {
            jValueOf = 0L;
        }
        C1147210fqm.LJ(1, null, jValueOf, getCurrentPage(), num, dialogInfo.LIZ.getValue(), dialogInfo.LIZIZ, z, 2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobTriggerEvent(String str, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        this.mCurrentTime = System.currentTimeMillis();
        this.mDialogInfo = dialogInfo;
        int value = dialogInfo.LIZ.getValue();
        String str2 = dialogInfo.LIZIZ;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("pop_type", value);
        eventMapBuilder.appendParam("key", str2);
        eventMapBuilder.appendParam("is_compensate", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_popup_trigger", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobTriggerEvent", "(Ljava/lang/String;ILjava/lang/String;Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobClickFailureEvent(String str, String str2, String failureReason, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LIZ(2, dialogInfo.LIZ.getValue(), failureReason, str, str2, dialogInfo.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobRequestFailureEvent(Integer num, String str, String str2, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LIZJ(2, dialogInfo.LIZ.getValue(), num, null, str, str2, dialogInfo.LIZIZ, z);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void tryShowRetentionDialog(final Activity activity, final int i, final String str, final String str2, final Function1<? super Integer, Unit> callback) {
        String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PopType popType = PopType.POP_TYPE_DYNAMIC;
        if (i == 1) {
            str3 = "delete_new_challenge_video";
        } else {
            str3 = "make_new_challenge_video_privacy";
        }
        final C0WJ2 c0wj2 = new C0WJ2(popType, str3, -1);
        if (!activity.isFinishing() && str != null && str.length() != 0) {
            ShortVideoTaskDummyServiceImpl.LIZ().queryRetentionDialogData(str, "creation_new_challenge_task", i, c0wj2, new InterfaceC1147080fqZ<C1147230fqo>() { // from class: X.0fqn
                @Override // X.InterfaceC1147080fqZ
                public final void onFailed(String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    callback.invoke(1);
                    GoldBoosterDialogImpl goldBoosterDialogImpl = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request failed, errMsg = ");
                    sb.append(errMsg);
                    goldBoosterDialogImpl.mobShowFailureEvent(StringBuilderCache.release(sb), c0wj2, false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request failed, errMsg = ");
                    sb2.append(errMsg);
                    ALog.i("GoldBoosterDialogImpl", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1147080fqZ
                public final void onSuccess(C1147230fqo c1147230fqo) {
                    PopupStruct popupStructLIZ;
                    C1147230fqo c1147230fqo2 = c1147230fqo;
                    Integer numValueOf = null;
                    if (c1147230fqo2 != null) {
                        popupStructLIZ = c1147230fqo2.LIZ();
                        numValueOf = Integer.valueOf(c1147230fqo2.LIZIZ());
                    } else {
                        popupStructLIZ = null;
                    }
                    if (popupStructLIZ != null && numValueOf != null && numValueOf.intValue() != 0) {
                        this.showRetentionDialog(activity, popupStructLIZ, callback, numValueOf.intValue(), str, i, str2, c0wj2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request suc, type = ");
                        sb.append(i);
                        ALog.i("GoldBoosterDialogImpl", StringBuilderCache.release(sb));
                        return;
                    }
                    callback.invoke(3);
                    boolean z = false;
                    this.mobShowFailureEvent("request return params error", c0wj2, false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request suc, but params error, ");
                    if (popupStructLIZ == null) {
                        z = true;
                    }
                    sb2.append(z);
                    sb2.append(", ");
                    sb2.append(numValueOf);
                    ALog.i("GoldBoosterDialogImpl", StringBuilderCache.release(sb2));
                }
            });
        } else {
            callback.invoke(3);
            mobShowFailureEvent("params error", c0wj2, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public void mobRequestSuccessEvent(long j, Integer num, String str, String str2, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        C1147210fqm.LIZJ(1, dialogInfo.LIZ.getValue(), num, Long.valueOf(j), str, str2, dialogInfo.LIZIZ, z);
    }

    public final void showRetentionDialog(Activity activity, PopupStruct popupStruct, final Function1<? super Integer, Unit> function1, final int i, final String str, int i2, final String str2, final C0WJ2 c0wj2) {
        final String str3;
        if (i2 == 1) {
            str3 = "delete";
        } else {
            str3 = "privacy";
        }
        final String str4 = str3;
        new PopupV2Processor(activity, popupStruct, new CustomPopup(activity) { // from class: com.ss.android.ugc.aweme.goldbooster.popup.activity.GoldBoosterDialogImpl.showRetentionDialog.1
            @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup, X.InterfaceC1145050fnI
            public void dismiss(DismissReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                dismiss();
                if (reason == DismissReason.Callback) {
                    function1.invoke(2);
                    C1147210fqm.LIZIZ(i, str, str3, "confirm", str2);
                    return;
                }
                C1147210fqm.LIZIZ(i, str, str3, "leave", str2);
            }
        }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.popup.activity.GoldBoosterDialogImpl.showRetentionDialog.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                GoldBoosterDialogImpl.this.mobShowSuccessEvent(c0wj2, 0, false);
                String groupId = str;
                String type = str4;
                int i3 = i;
                String str5 = str2;
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(type, "type");
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("group_id", groupId);
                eventMapBuilder.appendParam("type", type);
                if (str5 == null) {
                    str5 = "";
                }
                eventMapBuilder.appendParam("show_page", str5);
                eventMapBuilder.appendParam("coins", i3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_popup_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobDeletePopupShow", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
                return Unit.INSTANCE;
            }
        }, AFLambdaS323S0000000_25.get$arr$(295), false).LIZ();
        ALog.i("GoldBoosterDialogImpl", "showRetentionDialog is called");
    }
}
