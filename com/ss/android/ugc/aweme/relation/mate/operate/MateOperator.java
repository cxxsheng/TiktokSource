package com.ss.android.ugc.aweme.relation.mate.operate;

import X.C103M;
import X.C10XW;
import X.C10YN;
import X.C19294910Tw;
import X.C19304810Xr;
import X.C19311510a6;
import X.C19312010aB;
import X.C19315810an;
import X.C19340310ek;
import X.C19358710hi;
import X.C19358810hj;
import X.C19362310iI;
import X.C19471010zp;
import X.C194804113f;
import X.C194916117n;
import X.C1DCZ;
import X.C382040Erf;
import X.InterfaceC19305110Xu;
import X.InterfaceC19311610a7;
import X.InterfaceC19311910aA;
import X.InterfaceC19312310aE;
import X.InterfaceC19318710bG;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import X.InterfaceC19380410lD;
import X.RunnableC553580Lgf;
import android.app.Activity;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateActionType;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.RemoveMateResponse;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.MateRelationStructData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes33.dex */
public final class MateOperator implements InterfaceC19318710bG {
    public static final MateOperator LIZ = new MateOperator();

    public static AddMateActionType LJI(C19311510a6 c19311510a6) {
        MateRelationStructData mateRelation;
        AddMateActionType addMateActionType = c19311510a6.LIZJ;
        if (addMateActionType != null) {
            return addMateActionType;
        }
        User user = c19311510a6.LIZIZ;
        if (user != null && (mateRelation = user.getMateRelation()) != null && mateRelation.getMateApplyReverse() == 1) {
            return AddMateActionType.PASS;
        }
        return AddMateActionType.ADD;
    }

    public static Map LJ(AddMateExtraParams addMateExtraParams) {
        User author;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (addMateExtraParams.LJIILLIIL != null) {
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            Aweme aweme = addMateExtraParams.LJIILLIIL;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            boolean zLIZJ = interfaceC19380410lDLIZ.LIZJ(author, "mobAddFriendPanelShow");
            String str = ProfileManager.VERSION;
            if (!zLIZJ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_real_relation", obj);
            Aweme aweme2 = addMateExtraParams.LJIILLIIL;
            if (aweme2 == null || aweme2.isStrangerStory != 1) {
                str = "0";
            }
            linkedHashMap.put("is_stranger_story", str);
        }
        return linkedHashMap;
    }

    public static void LIZLLL(EventMapBuilder eventMapBuilder, AddMateExtraParams addMateExtraParams) {
        String str;
        String strInvoke;
        Function0<String> function0 = addMateExtraParams.LJIILJJIL;
        String strInvoke2 = null;
        if (function0 != null && (strInvoke = function0.invoke()) != null && strInvoke.length() != 0) {
            Function0<String> function02 = addMateExtraParams.LJIILJJIL;
            if (function02 != null) {
                strInvoke2 = function02.invoke();
            }
            eventMapBuilder.appendParam("card_type", strInvoke2);
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            str = "joined_group";
        } else {
            str = "no_join_group";
        }
        eventMapBuilder.appendParam("status", str);
    }

    public static void LJIILIIL(C103M c103m, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMateStatusIfNeed: status=");
        sb.append(i);
        sb.append(", isLocalizeMateSupportSingle=");
        sb.append(C382040Erf.LIZJ());
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        if (C382040Erf.LIZJ()) {
            c103m.LIZLLL = Integer.valueOf(i);
        }
    }

    public static void LIZJ(C19311510a6 userParams, AddMateExtraParams extraParams, InterfaceC19311910aA interfaceC19311910aA) {
        Intrinsics.checkNotNullParameter(userParams, "userParams");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrAcceptMate: userParams=");
        sb.append(userParams);
        sb.append(", extraParams=");
        sb.append(extraParams);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        interfaceC19311910aA.LIZIZ();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateOperator$addOrAcceptMate$1(userParams, extraParams, new C194804113f("mate_state", "write", extraParams.LJI), interfaceC19311910aA, null), 2, null);
    }

    public static void LJIIJ(String str, User user, AddMateExtraParams addMateExtraParams) {
        String uid;
        String str2;
        FollowUserEvent followUserEvent = new FollowUserEvent(str);
        String str3 = addMateExtraParams.LJIIIIZZ;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        followUserEvent.LIZJ = str3;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        followUserEvent.LJJJLL = uid;
        followUserEvent.LLFII = uid;
        String str5 = addMateExtraParams.LJIIJ;
        if (str5 == null) {
            str5 = "";
        }
        followUserEvent.LJJJJZI = str5;
        String str6 = addMateExtraParams.LJIIIZ;
        if (str6 == null) {
            str6 = "";
        }
        followUserEvent.LJJLI = str6;
        Aweme aweme = addMateExtraParams.LJIILLIIL;
        if (aweme != null) {
            followUserEvent.LJJJJIZL(addMateExtraParams.LJIIZILJ, aweme);
        }
        if (user != null && user.getFollowerStatus() == 1) {
            str2 = "mutual";
        } else {
            str2 = "single";
        }
        followUserEvent.LJJZ = str2;
        if (Intrinsics.areEqual(str, "follow")) {
            followUserEvent.LIZLLL("is_add_friend", ProfileManager.VERSION);
            String str7 = addMateExtraParams.LJIJ;
            if (str7 != null) {
                str4 = str7;
            }
            followUserEvent.LIZLLL("comment_id", str4);
        } else if (Intrinsics.areEqual(str, "follow_cancel")) {
            followUserEvent.LIZLLL("is_friend", ProfileManager.VERSION);
        }
        followUserEvent.post();
    }

    public final void LIZIZ(List userParams, AddMateExtraParams addMateExtraParams, C194916117n c194916117n) {
        Intrinsics.checkNotNullParameter(userParams, "userParams");
        Intrinsics.checkNotNullParameter(addMateExtraParams, "addMateExtraParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMates: userParamsSize=");
        sb.append(((ArrayList) userParams).size());
        sb.append(", addMateExtraParams=");
        sb.append(addMateExtraParams);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateOperator$addMates$1(userParams, addMateExtraParams, new C194804113f("mate_state", "write", "addMatesBatch"), c194916117n, null), 2, null);
    }

    public final void LJIIJJI(C19311510a6 userParams, AddMateExtraParams addMateExtraParams, InterfaceC19311910aA<RemoveMateResponse> interfaceC19311910aA) {
        Intrinsics.checkNotNullParameter(userParams, "userParams");
        Intrinsics.checkNotNullParameter(addMateExtraParams, "addMateExtraParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMate: userParams=");
        sb.append(userParams);
        sb.append(", addMateExtraParams=");
        sb.append(addMateExtraParams);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        if (interfaceC19311910aA != null) {
            interfaceC19311910aA.LIZIZ();
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateOperator$removeMate$1(userParams, new C194804113f("mate_state", "write", addMateExtraParams.LJI), addMateExtraParams, interfaceC19311910aA, null), 2, null);
    }

    public static void LJIIIIZZ(User user, AddMateExtraParams addMateExtraParams, boolean z) {
        int followStatus;
        int i;
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", addMateExtraParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", addMateExtraParams.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", addMateExtraParams.LJIIIZ);
        if (user == null) {
            followStatus = -1;
        } else if (!C19315810an.LIZIZ(user) && C19315810an.LJIIJ(user)) {
            followStatus = 3;
        } else {
            followStatus = user.getFollowStatus();
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        if (user != null && C19315810an.LJIIIIZZ(user)) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_follow_request", i);
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpService.INSTANCE.isNewStoryListEnable() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_initiator", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_familiar", C1DCZ.LIZIZ.LIZ().LIZJ(user, "mate_operator") ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam(LJ(addMateExtraParams));
        LIZLLL(eventMapBuilderNewBuilder, addMateExtraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator", "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator", "mobAddFriendPanelShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/socialrelation/relation/mate/operate/AddMateExtraParams;Z)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.10a4] */
    public static void LJIIL(C19311510a6 c19311510a6, AddMateExtraParams addMateExtraParams, final String str) {
        String first;
        String uid;
        String secUid;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestRemark: userParams=");
        sb.append(c19311510a6);
        sb.append(", addMateExtraParams=");
        sb.append(addMateExtraParams);
        sb.append(", formerToast=");
        sb.append(str);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        Pair<String, Integer> pair = c19311510a6.LJ;
        if (pair != null && pair.getFirst() != null) {
            InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
            Pair<String, Integer> pair2 = c19311510a6.LJ;
            String str2 = "";
            if (pair2 == null || (first = pair2.getFirst()) == null) {
                first = "";
            }
            User user = c19311510a6.LIZIZ;
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            User user2 = c19311510a6.LIZIZ;
            if (user2 == null || (secUid = user2.getSecUid()) == null) {
                secUid = "";
            }
            String str3 = addMateExtraParams.LJIIIIZZ;
            if (str3 != null) {
                str2 = str3;
            }
            Pair<String, Integer> pair3 = c19311510a6.LJ;
            if (pair3 != null) {
                iIntValue = pair3.getSecond().intValue();
            } else {
                iIntValue = 0;
            }
            interfaceC19305110XuRemarkNameService.LJ(new C19340310ek(iIntValue, first, uid, secUid, str2), new C10YN() { // from class: X.10a4
                @Override // X.InterfaceC19340710eo
                public final void onSuccess(String remarkName) {
                    Intrinsics.checkNotNullParameter(remarkName, "remarkName");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestRemark.onSuccess: remarkName=");
                    sb2.append(remarkName);
                    RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                    String str4 = str;
                    if (str4 != null) {
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new RunnableC553580Lgf(str4));
                    }
                }

                @Override // X.C10YN
                public final void LIZ(Throwable throwable) {
                    String errorMsg;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestRemark.onFail: error=");
                    sb2.append(throwable.getMessage());
                    RelationLog.LIZ("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                    if (throwable instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) throwable;
                        if (apiServerException.getErrorCode() == 2550) {
                            errorMsg = ResUtilKt.getString(R.string.__res_0x7f1175c7);
                        } else {
                            errorMsg = apiServerException.getErrorMsg();
                        }
                        Intrinsics.checkNotNull(errorMsg);
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new RunnableC553580Lgf(errorMsg));
                        return;
                    }
                    FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.099z
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int a = R.string.__res_0x7f1175ab;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Toast toast;
                            WeakReference<Toast> weakReference = DuxToast.lastShownToast;
                            if (weakReference != null && (toast = weakReference.get()) != null) {
                                toast.cancel();
                            }
                            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), this.a);
                        }
                    });
                }
            });
            return;
        }
        if (str != null) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new RunnableC553580Lgf(str));
        }
        RelationLog.i("Social_Relation_MateOperator", "requestRemark: remarkInfo is null, returning");
    }

    public static void LJIIIZ(User user, AddMateExtraParams addMateExtraParams, String str, String str2) {
        InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
        C10XW c10xw = new C10XW();
        c10xw.LIZIZ = addMateExtraParams.LJIIIIZZ;
        c10xw.LIZ = user;
        c10xw.LIZJ = str;
        c10xw.LIZLLL = str2;
        c10xw.LJ = addMateExtraParams.LJIIJ;
        c10xw.LJFF = addMateExtraParams.LJIIIZ;
        interfaceC19305110XuRemarkNameService.LJFF(new C19304810Xr(c10xw));
    }

    public final void LJFF(final AddMateExtraParams extraParams, final C19311510a6 userParams, final Function1 function1, final Function1 function12) {
        Intrinsics.checkNotNullParameter(userParams, "userParams");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.10We
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                Function1<Exception, Unit> function13 = function12;
                if (function13 != null) {
                    function13.invoke(exc);
                }
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                Function1<FollowStatus, Unit> function13 = function1;
                if (function13 != null) {
                    function13.invoke(followStatus);
                }
                MateOperator.LIZ.LJIIJJI(userParams, extraParams, null);
            }
        });
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(userParams.LIZ);
        int i = extraParams.LIZLLL;
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = i;
        c19358710hi.LJI = extraParams.LJIIIIZZ;
        c19358710hi.LJIIZILJ = extraParams.LJIIIZ;
        c19358710hi.LIZLLL = extraParams.LIZ;
        c19358710hi.LJ = extraParams.LIZIZ;
        c19358710hi.LJIJ = extraParams.LIZJ;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        LJIIJ("follow_cancel", userParams.LIZIZ, extraParams);
    }

    @Override // X.InterfaceC19318710bG
    public final void LIZ(final Activity activity, final AddMateExtraParams addMateExtraParams, final C19311510a6 userParams, final InterfaceC19312310aE interfaceC19312310aE, final InterfaceC19311910aA interfaceC19311910aA) {
        Intrinsics.checkNotNullParameter(userParams, "userParams");
        Intrinsics.checkNotNullParameter(addMateExtraParams, "addMateExtraParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerAddMatePanel: activity=");
        sb.append(activity);
        sb.append(", userParams=");
        sb.append(userParams);
        sb.append(", addMateExtraParams=");
        sb.append(addMateExtraParams);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        if (!(activity instanceof FragmentActivity)) {
            RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel: activity is not FragmentActivity, returning");
            return;
        }
        if (LJI(userParams) == AddMateActionType.PASS && !addMateExtraParams.LJ) {
            RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel: actionType is PASS and not forcing show add panel");
            LIZJ(userParams, addMateExtraParams, new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10a8
                @Override // X.InterfaceC19311910aA
                public final void LIZIZ() {
                    RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.addOrAcceptMate.onRequestStart");
                    InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA2 = interfaceC19311910aA;
                    if (interfaceC19311910aA2 != null) {
                        interfaceC19311910aA2.LIZIZ();
                    }
                }

                @Override // X.InterfaceC19311910aA
                public final void onRequestFailed(Throwable th) {
                    String message;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("triggerAddMatePanel.addOrAcceptMate.onRequestFailed: error=");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    RelationLog.LIZ("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                    InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA2 = interfaceC19311910aA;
                    if (interfaceC19311910aA2 != null) {
                        interfaceC19311910aA2.onRequestFailed(th);
                    }
                }

                @Override // X.InterfaceC19311910aA
                public final void LIZ(OperateMateResponse operateMateResponse) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("triggerAddMatePanel.addOrAcceptMate.onRequestSuccess: response=");
                    sb2.append(operateMateResponse);
                    RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                    InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA2 = interfaceC19311910aA;
                    if (interfaceC19311910aA2 != null) {
                        interfaceC19311910aA2.LIZ(operateMateResponse);
                    }
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    InterfaceC19311610a7 interfaceC19311610a7LJI = C19362310iI.LIZIZ.LJI();
                    FragmentActivity fragmentActivity = (FragmentActivity) activity;
                    C19311510a6 c19311510a6 = userParams;
                    User user = c19311510a6.LIZIZ;
                    AddMateExtraParams addMateExtraParams2 = addMateExtraParams;
                    String str = addMateExtraParams2.LJIIIIZZ;
                    if (str == null) {
                        str = "";
                    }
                    interfaceC19311610a7LJI.LIZ(fragmentActivity, user, str, new C19312110aC(interfaceC19312310aE, c19311510a6, addMateExtraParams2, booleanRef));
                    MateOperator.LJIIIIZZ(userParams.LIZIZ, addMateExtraParams, true);
                }
            });
            return;
        }
        RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel: actionType is not PASS or forcing show add panel");
        InterfaceC19311610a7 interfaceC19311610a7LJI = C19362310iI.LIZIZ.LJI();
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        User user = userParams.LIZIZ;
        String str = addMateExtraParams.LJIIIIZZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = addMateExtraParams.LJIIL;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = addMateExtraParams.LJII;
        if (str4 != null) {
            str2 = str4;
        }
        interfaceC19311610a7LJI.LIZLLL(fragmentActivity, user, str, str3, str2, new C19312010aB(activity, addMateExtraParams, userParams, interfaceC19312310aE, interfaceC19311910aA));
        LJIIIIZZ(userParams.LIZIZ, addMateExtraParams, false);
    }

    public static void LJII(User user, AddMateExtraParams addMateExtraParams, boolean z, boolean z2, boolean z3, String str) {
        int followStatus;
        int i;
        String uid;
        String strLIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", addMateExtraParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", addMateExtraParams.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", addMateExtraParams.LJIIIZ);
        if (user == null) {
            followStatus = -1;
        } else if (!C19315810an.LIZIZ(user) && C19315810an.LJIIJ(user)) {
            followStatus = 3;
        } else {
            followStatus = user.getFollowStatus();
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        if (user != null && C19315810an.LJIIIIZZ(user)) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_follow_request", i);
        eventMapBuilderNewBuilder.appendParam("is_initiator", !z ? 1 : 0);
        String aid = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("is_familiar", C1DCZ.LIZIZ.LIZ().LIZJ(user, "mate_operator") ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("chat_type", addMateExtraParams.LJIIL);
        eventMapBuilderNewBuilder.appendParam("previous_page_position", addMateExtraParams.LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("is_postscript", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("postscript_type", str);
        eventMapBuilderNewBuilder.appendParam("is_remark", z3 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("hide_rec_follow_button", ObjectExtKt.toInt(addMateExtraParams.LJIILL));
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpService.INSTANCE.isNewStoryListEnable() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("recommend_type", addMateExtraParams.LJIJI);
        if (user != null) {
            strLIZ = C19294910Tw.LIZ(user);
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", strLIZ);
        Aweme aweme = addMateExtraParams.LJIILLIIL;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam(LJ(addMateExtraParams));
        String str2 = addMateExtraParams.LJIIJJI;
        if (str2 != null && str2.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("friend_panel_page", str2);
        }
        LIZLLL(eventMapBuilderNewBuilder, addMateExtraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator", "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator", "mobAddFriend", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/socialrelation/relation/mate/operate/AddMateExtraParams;ZZZLjava/lang/String;)V", "0");
    }
}
