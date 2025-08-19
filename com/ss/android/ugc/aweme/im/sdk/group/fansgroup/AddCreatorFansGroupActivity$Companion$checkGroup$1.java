package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C097D;
import X.C1740710vI2;
import X.C1833110xh4;
import X.C1833130xh6;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C557080LmJ;
import X.C559630LqQ;
import X.C562700LvN;
import X.C562710LvO;
import X.C562720LvP;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckFilterInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity$Companion$checkGroup$1", f = "AddCreatorFansGroupActivity.kt", i = {}, l = {214}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AddCreatorFansGroupActivity$Companion$checkGroup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $canSetShowAtProfile;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ C1833130xh6 $setting;
    public final /* synthetic */ int $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddCreatorFansGroupActivity$Companion$checkGroup$1(int i, C1833130xh6 c1833130xh6, Context context, boolean z, String str, Continuation<? super AddCreatorFansGroupActivity$Companion$checkGroup$1> continuation) {
        super(2, continuation);
        this.$source = i;
        this.$setting = c1833130xh6;
        this.$context = context;
        this.$canSetShowAtProfile = z;
        this.$enterFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddCreatorFansGroupActivity$Companion$checkGroup$1(this.$source, this.$setting, this.$context, this.$canSetShowAtProfile, this.$enterFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Integer numLJI;
        FragmentManager supportFragmentManager;
        String strLIZLLL;
        String strLJ;
        String strLIZ;
        String strLIZ2;
        int iIntValue;
        Integer numLIZLLL;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        FragmentActivity fragmentActivity = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orThrow);
            } else {
                ResultKt.throwOnFailure(orThrow);
                int i2 = this.$source;
                this.label = 1;
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1(i2, null), 3, null);
                deferredAsync$default.invokeOnCompletion(new ALambdaS477S0200000_4(deferredAsync$default, (Deferred<? extends C097D>) safeContinuation, (Continuation<? super C097D>) 42));
                orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GroupActionCheckResponse groupActionCheckResponse = (GroupActionCheckResponse) orThrow;
            if (groupActionCheckResponse != null && groupActionCheckResponse.status_code == 0) {
                Integer numLJJLIIIJLJLI = groupActionCheckResponse.LJJLIIIJLJLI();
                if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 0) {
                    C1833130xh6 c1833130xh6 = this.$setting;
                    if (c1833130xh6 != null && (numLIZLLL = c1833130xh6.LIZLLL()) != null) {
                        iIntValue = numLIZLLL.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    if (iIntValue > 0) {
                        C1833110xh4.LIZIZ(this.$context, this.$setting, this.$canSetShowAtProfile, this.$enterFrom);
                    } else {
                        C1833110xh4.LIZ(this.$setting);
                        Context context = this.$context;
                        DuxToast.showToast(context, context.getString(R.string.__res_0x7f113ddb), (Drawable) null);
                    }
                } else if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 1) {
                    Context context2 = this.$context;
                    C1833130xh6 c1833130xh6LJJLIIIJLLLLLLLZ = groupActionCheckResponse.LJJLIIIJLLLLLLLZ();
                    if (c1833130xh6LJJLIIIJLLLLLLLZ == null) {
                        c1833130xh6LJJLIIIJLLLLLLLZ = this.$setting;
                    }
                    C1833110xh4.LIZIZ(context2, c1833130xh6LJJLIIIJLLLLLLLZ, this.$canSetShowAtProfile, this.$enterFrom);
                } else if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 2) {
                    C1833110xh4.LIZ(groupActionCheckResponse.LJJLIIIJLLLLLLLZ());
                    C562720LvP c562720LvPLJJLJ = groupActionCheckResponse.LJJLJ();
                    if (c562720LvPLJJLJ != null) {
                        numLJI = c562720LvPLJJLJ.LJI();
                    } else {
                        numLJI = null;
                    }
                    if (numLJI != null && numLJI.intValue() == 1) {
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJI(c562720LvPLJJLJ.LIZIZ(), "status");
                        c1849320y7D.LJJIFFI("pop_type", "2");
                        C1866710yZG.LJFF("nomore_fan_group_pop_show", c1849320y7D.builder());
                        Context context3 = this.$context;
                        C562700LvN c562700LvNLJIIIIZZ = c562720LvPLJJLJ.LJIIIIZZ();
                        if (c562700LvNLJIIIIZZ != null) {
                            strLIZ2 = c562700LvNLJIIIIZZ.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        DuxToast.showToast(context3, strLIZ2, (Drawable) null);
                    } else if (numLJI != null && numLJI.intValue() == 2) {
                        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D2.LJI(c562720LvPLJJLJ.LIZIZ(), "status");
                        c1849320y7D2.LJJIFFI("pop_type", ProfileManager.VERSION);
                        C1866710yZG.LJFF("nomore_fan_group_pop_show", c1849320y7D2.builder());
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.$context);
                        C562710LvO c562710LvOLJFF = c562720LvPLJJLJ.LJFF();
                        String str2 = "";
                        if (c562710LvOLJFF == null || (strLIZLLL = c562710LvOLJFF.LIZLLL()) == null) {
                            strLIZLLL = "";
                        }
                        duxAlertDialogBuilder.message(strLIZLLL);
                        C562710LvO c562710LvOLJFF2 = c562720LvPLJJLJ.LJFF();
                        if (c562710LvOLJFF2 == null || (strLJ = c562710LvOLJFF2.LJ()) == null) {
                            strLJ = "";
                        }
                        duxAlertDialogBuilder.title(strLJ);
                        C562710LvO c562710LvOLJFF3 = c562720LvPLJJLJ.LJFF();
                        if (c562710LvOLJFF3 != null && (strLIZ = c562710LvOLJFF3.LIZ()) != null) {
                            str2 = strLIZ;
                        }
                        duxAlertDialogBuilder.positiveButton(str2, AFLambdaS426S0000000_13.get$arr$(39));
                        duxAlertDialogBuilder.show();
                    } else if (numLJI != null && numLJI.intValue() == 3) {
                        Activity activityLJ = C1740710vI2.LJ();
                        if (activityLJ instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) activityLJ;
                        }
                        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                            C557080LmJ c557080LmJ = ImUnCreateGroupDialogFragment.Companion;
                            GroupActionCheckFilterInfo groupActionCheckFilterInfoLIZLLL = c562720LvPLJJLJ.LIZLLL();
                            c557080LmJ.getClass();
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("params", groupActionCheckFilterInfoLIZLLL);
                            ImUnCreateGroupDialogFragment imUnCreateGroupDialogFragment = new ImUnCreateGroupDialogFragment();
                            imUnCreateGroupDialogFragment.setArguments(bundle);
                            imUnCreateGroupDialogFragment.show(supportFragmentManager, "ImUnCreateGroupDialogFragment");
                        }
                    } else {
                        C1833110xh4.LIZIZ(this.$context, this.$setting, this.$canSetShowAtProfile, this.$enterFrom);
                    }
                } else {
                    C1833110xh4.LIZIZ(this.$context, this.$setting, this.$canSetShowAtProfile, this.$enterFrom);
                }
            } else {
                Context context4 = this.$context;
                if (groupActionCheckResponse != null) {
                    str = groupActionCheckResponse.status_msg;
                } else {
                    str = null;
                }
                DuxToast.showToast(context4, str, (Drawable) null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.AddCreatorFansGroupActivity$Companion$checkGroup$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        return Unit.INSTANCE;
    }
}
