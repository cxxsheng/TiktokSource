package com.ss.android.ugc.aweme.live.livehostimpl;

import X.C0C7V;
import X.C0C7X;
import X.C0C7Y;
import X.C0C7Z;
import X.C0G0D;
import X.C148W;
import X.C14BS;
import X.C15JT;
import X.C1836420xmP;
import X.C2250901Cwf;
import X.C2251091Cwy;
import X.C2251161Cx5;
import X.C2251201Cx9;
import X.InterfaceC1062900den;
import X.InterfaceC20521715Bs;
import X.InterfaceC2250911Cwg;
import X.InterfaceC2251061Cwv;
import X.InterfaceC2251081Cwx;
import X.InterfaceC2251131Cx2;
import X.InterfaceC312590C7a;
import Y.AFunctionS479S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livehostapi.business.IHostSocial;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.FriendRoomCommentMobParams;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FlsInviteFriendResp;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.interaction.api.mention.IMentionView;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS342S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class LiveHostSocial implements IHostSocial {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(376));

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void showLiveCircleDetailDialog(Activity activity, long j, String circleName, String enterFrom, String liveType, String functionType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(circleName, "circleName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
    }

    public final InterfaceC2251081Cwx LIZJ() {
        return (InterfaceC2251081Cwx) this.a.getValue();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final boolean canCreateFlsRoom() {
        return FlsExpServiceImpl.LJIIJ().LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void detachVideoCommentPanel() {
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().onLive520RoomDetach();
    }

    public final class InviteFriendsConfigImpl implements IMiddlewareHostSocial.InviteFriendsConfig {
        public static final /* synthetic */ KProperty<Object>[] LJJII;
        public final InvitePanelConfig LIZ;
        public final KMutableProperty0 LIZIZ;
        public final KMutableProperty0 LIZJ;
        public final KMutableProperty0 LIZLLL;
        public final KMutableProperty0 LJ;
        public final KMutableProperty0 LJFF;
        public final KMutableProperty0 LJI;
        public final KMutableProperty0 LJII;
        public final KMutableProperty0 LJIIIIZZ;
        public final KMutableProperty0 LJIIIZ;
        public final KMutableProperty0 LJIIJ;
        public final KMutableProperty0 LJIIJJI;
        public Function1<? super String, Boolean> LJIIL;
        public IRoom LJIILIIL;
        public final KMutableProperty0 LJIILJJIL;
        public final KMutableProperty0 LJIILL;
        public final KMutableProperty0 LJIILLIIL;
        public final KMutableProperty0 LJIIZILJ;
        public final KMutableProperty0 LJIJ;
        public final KMutableProperty0 LJIJI;
        public final KMutableProperty0 LJIJJ;
        public final KMutableProperty0 LJIJJLI;
        public final KMutableProperty0 LJIL;
        public final KMutableProperty0 LJJ;
        public IMiddlewareHostSocial.InviteFriendsConfig.Listener LJJI;
        public final /* synthetic */ LiveHostSocial LJJIFFI;

        static {
            MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "titlePart1", "getTitlePart1()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl);
            MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "titlePart2", "getTitlePart2()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl2);
            MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "subtitlePart1", "getSubtitlePart1()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl3);
            MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "subtitlePart2", "getSubtitlePart2()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl4);
            MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "joinBtnTextEnabled", "getJoinBtnTextEnabled()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl5);
            MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "joinBtnTextDisabled", "getJoinBtnTextDisabled()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl6);
            MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "inviteBtnTextEnabled", "getInviteBtnTextEnabled()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl7);
            MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "inviteBtnTextDisabled", "getInviteBtnTextDisabled()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl8);
            MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "panelTitle", "getPanelTitle()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl9);
            MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "hint", "getHint()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl10);
            MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "schema", "getSchema()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl11);
            MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "liveType", "getLiveType()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl12);
            MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "functionType", "getFunctionType()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl13);
            MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl14);
            MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "enterFromMerge", "getEnterFromMerge()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl15);
            MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "enterMethod", "getEnterMethod()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl16);
            MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "actionType", "getActionType()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl17);
            MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "requestId", "getRequestId()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl18);
            MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "logPb", "getLogPb()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl19);
            MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "videoId", "getVideoId()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl20);
            MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(InviteFriendsConfigImpl.class, "userType", "getUserType()Ljava/lang/String;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl21);
            LJJII = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21};
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void LIZ(Integer num) {
            this.LIZ.LJJJJL = num;
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setActionType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIJI;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setEnterFrom(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIILLIIL;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setEnterFromMerge(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIIZILJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setEnterMethod(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setFunctionType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIILL;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setHint(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJIIJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setInviteBtnTextDisabled(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJIIIIZZ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setInviteBtnTextEnabled(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJII;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setJoinBtnTextDisabled(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJI;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setJoinBtnTextEnabled(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJFF;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setLiveType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIILJJIL;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setLogPb(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIJJLI;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setPanelTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIIIZ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setRequestId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIJJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setSchema(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJIIJJI;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setShowInnerPush(Boolean bool) {
            boolean zBooleanValue;
            InvitePanelConfig invitePanelConfig = this.LIZ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            invitePanelConfig.LJJJJIZL = zBooleanValue;
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setSubtitlePart1(String str) {
            KMutableProperty0 kMutableProperty0 = this.LIZLLL;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setSubtitlePart2(String str) {
            KMutableProperty0 kMutableProperty0 = this.LJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setTitlePart1(String str) {
            KMutableProperty0 kMutableProperty0 = this.LIZIZ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setTitlePart2(String str) {
            KMutableProperty0 kMutableProperty0 = this.LIZJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setUserType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJJ;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setVideoId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            KMutableProperty0 kMutableProperty0 = this.LJIL;
            KProperty<Object>[] kPropertyArr = LJJII;
            C2251201Cx9.LIZ((MutablePropertyReference0Impl) kMutableProperty0, str);
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setUserListFilter(final Function1<? super String, Boolean> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LJIIL = value;
            this.LIZ.LJJJJJ = new C15JT(value) { // from class: X.15JS
                public final Function1<String, Boolean> LIZ;

                {
                    Intrinsics.checkNotNullParameter(value, "predicate");
                    this.LIZ = value;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C15JT
                public final boolean LIZ(C2250901Cwf user) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(user, "user");
                    try {
                        objCreateFailure = user.LIZ;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.liv502", "fil", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                        return ((Boolean) this.LIZ.invoke(objCreateFailure)).booleanValue();
                    }
                    return false;
                }
            };
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setListener(final IMiddlewareHostSocial.InviteFriendsConfig.Listener listener) {
            this.LJJI = listener;
            if (listener == null) {
                return;
            }
            this.LIZ.LJIILJJIL = new OnInviteClickListenerImpl(this.LJJIFFI, listener);
            this.LIZ.LJIILLIIL = new InterfaceC2251061Cwv(listener) { // from class: X.1Cx8
                public final IMiddlewareHostSocial.InviteFriendsConfig.Listener LIZ;

                @Override // X.InterfaceC2251061Cwv
                public final void onDismiss() {
                    this.LIZ.onDismiss();
                }

                @Override // X.InterfaceC2251061Cwv
                public final void onShow() {
                    this.LIZ.onShow();
                }

                {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.LIZ = listener;
                }
            };
            this.LIZ.LJIJ = new OnContactSelectListenerImpl(this.LJJIFFI, listener);
            this.LIZ.LJIIZILJ = new InterfaceC20521715Bs(listener) { // from class: X.1Cx7
                public final IMiddlewareHostSocial.InviteFriendsConfig.Listener LIZ;

                @Override // X.InterfaceC20521715Bs
                public final void onDismiss() {
                    this.LIZ.onDismiss(null);
                }

                @Override // X.InterfaceC20521715Bs
                public final void onShow(Map<String, String> map) {
                    this.LIZ.onShow(map);
                }

                {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.LIZ = listener;
                }
            };
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void setRoomType(com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig.RoomType r4) {
            /*
                r3 = this;
                com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r2 = r3.LIZ
                if (r4 == 0) goto Lf
                int[] r1 = X.C0CF6.LIZ
                int r0 = r4.ordinal()
                r0 = r1[r0]
                switch(r0) {
                    case 1: goto L13;
                    case 2: goto L16;
                    case 3: goto L19;
                    case 4: goto L1c;
                    case 5: goto L1f;
                    case 6: goto L22;
                    default: goto Lf;
                }
            Lf:
                r0 = 0
            L10:
                r2.LJJIJIL = r0
                return
            L13:
                com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum r0 = com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum.DI_KTV
                goto L10
            L16:
                com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum r0 = com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum.DI_VIDEO
                goto L10
            L19:
                com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum r0 = com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum.DI_VOICE
                goto L10
            L1c:
                com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum r0 = com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum.DI_SHORT_VIDEO
                goto L10
            L1f:
                com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum r0 = com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum.DI_FAMILIAR_KTV
                goto L10
            L22:
                com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum r0 = com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum.DI_AUDIENCE
                goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial.InviteFriendsConfigImpl.setRoomType(com.bytedance.android.livehostapi.business.IMiddlewareHostSocial$InviteFriendsConfig$RoomType):void");
        }

        @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig
        public final void setRoom(IRoom iRoom) {
            String idStr;
            String idString;
            IBaseUser owner;
            IBaseUser owner2;
            this.LJIILIIL = iRoom;
            InvitePanelConfig invitePanelConfig = this.LIZ;
            if (iRoom == null || (idStr = iRoom.getIdStr()) == null) {
                idStr = "";
            }
            invitePanelConfig.getClass();
            invitePanelConfig.LIZ = idStr;
            InvitePanelConfig invitePanelConfig2 = this.LIZ;
            String secUid = null;
            if (iRoom != null && (owner2 = iRoom.getOwner()) != null) {
                idString = owner2.getIdString();
            } else {
                idString = null;
            }
            invitePanelConfig2.LIZIZ = idString;
            InvitePanelConfig invitePanelConfig3 = this.LIZ;
            if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                secUid = owner.getSecUid();
            }
            invitePanelConfig3.LIZJ = secUid;
            this.LIZ.LIZLLL((Room) ModelUtilsKt.LIZ(Room.class, iRoom));
        }

        public InviteFriendsConfigImpl(LiveHostSocial liveHostSocial, final InvitePanelConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.LJJIFFI = liveHostSocial;
            this.LIZ = config;
            this.LIZIZ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$titlePart1$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIJLIJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJIJLIJ = str;
                    invitePanelConfig.LIZ().LIZ = str;
                }
            };
            this.LIZJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$titlePart2$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIL;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJIL = str;
                    invitePanelConfig.LIZ().LIZIZ = str;
                }
            };
            this.LIZLLL = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$subtitlePart1$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIZ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJIZ = str;
                    invitePanelConfig.LIZ().LIZJ = str;
                }
            };
            this.LJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$subtitlePart2$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJJ = str;
                    invitePanelConfig.LIZ().LIZLLL = str;
                }
            };
            this.LJFF = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$joinBtnTextEnabled$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJJI;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJJI = str;
                    invitePanelConfig.LIZ().LJ = str;
                }
            };
            this.LJI = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$joinBtnTextDisabled$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJJIL;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJJIL = str;
                    invitePanelConfig.LIZ().LJFF = str;
                }
            };
            this.LJII = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$inviteBtnTextEnabled$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJI;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((InvitePanelConfig) this.receiver).LJI = (String) obj;
                }
            };
            this.LJIIIIZZ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$inviteBtnTextDisabled$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJII;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((InvitePanelConfig) this.receiver).LJII = (String) obj;
                }
            };
            this.LJIIIZ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$panelTitle$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LIZLLL;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    invitePanelConfig.LIZLLL = str;
                }
            };
            this.LJIIJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$hint$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJJJI;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJJJI = str;
                    invitePanelConfig.LIZ().LJII = str;
                }
            };
            this.LJIIJJI = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$schema$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJJJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String str = (String) obj;
                    invitePanelConfig.LJJJJ = str;
                    invitePanelConfig.LIZ().LJI = str;
                }
            };
            AFLambdaS356S0000000_4.get$arr$(401);
            this.LJIILJJIL = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$liveType$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJI;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJI = value;
                    invitePanelConfig.LIZIZ().put("live_type", value);
                }
            };
            this.LJIILL = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$functionType$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIFFI;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIFFI = value;
                    invitePanelConfig.LIZIZ().put("function_type", value);
                }
            };
            this.LJIILLIIL = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$enterFrom$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJ = value;
                    invitePanelConfig.LIZIZ().put("enter_from", value);
                }
            };
            this.LJIIZILJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$enterFromMerge$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJII;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJII = value;
                    invitePanelConfig.LIZIZ().put("enter_from_merge", value);
                }
            };
            this.LJIJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$enterMethod$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIII;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIII = value;
                    invitePanelConfig.LIZIZ().put("enter_method", value);
                }
            };
            this.LJIJI = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$actionType$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIIJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIIJ = value;
                    invitePanelConfig.LIZIZ().put("action_type", value);
                }
            };
            this.LJIJJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$requestId$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIIJZLJL;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIIJZLJL = value;
                    invitePanelConfig.LIZIZ().put("request_id", value);
                }
            };
            this.LJIJJLI = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$logPb$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIIZ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIIZ = value;
                    invitePanelConfig.LIZIZ().put("log_pb", value);
                }
            };
            this.LJIL = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$videoId$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIIZI;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIIZI = value;
                    invitePanelConfig.LIZIZ().put("video_id", value);
                }
            };
            this.LJJ = new MutablePropertyReference0Impl(config) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial$InviteFriendsConfigImpl$userType$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InvitePanelConfig) this.receiver).LJJIJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    InvitePanelConfig invitePanelConfig = (InvitePanelConfig) this.receiver;
                    String value = (String) obj;
                    invitePanelConfig.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    invitePanelConfig.LJJIJ = value;
                    invitePanelConfig.LIZIZ().put("user_type", value);
                }
            };
        }
    }

    public final InvitePanelConfig LIZIZ(Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> function1) {
        InvitePanelConfig invitePanelConfig = new InvitePanelConfig();
        function1.invoke(new InviteFriendsConfigImpl(this, invitePanelConfig));
        return invitePanelConfig;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void injectSyncInfoListener(C0C7Y c0c7y) {
        Intrinsics.checkNotNullParameter(null, "postMessageMan");
        FeedLiveShareServiceImpl.LJIIL().getMessageService();
        throw null;
    }

    public final class OnContactSelectListenerImpl implements InterfaceC2251131Cx2 {
        public final IMiddlewareHostSocial.InviteFriendsConfig.Listener LIZ;
        public final /* synthetic */ LiveHostSocial LIZIZ;

        @Override // X.InterfaceC2251131Cx2
        public final void LIZ(List<C2250901Cwf> userList) {
            Intrinsics.checkNotNullParameter(userList, "userList");
            IMiddlewareHostSocial.InviteFriendsConfig.Listener listener = this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
            Iterator<C2250901Cwf> it = userList.iterator();
            while (it.hasNext()) {
                arrayList.add(new InviteSimpleUserDelegate(it.next()));
            }
            listener.onInvite(arrayList, new ALambdaS984S0100000_48(this.LIZIZ, 33));
        }

        public OnContactSelectListenerImpl(LiveHostSocial liveHostSocial, IMiddlewareHostSocial.InviteFriendsConfig.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LIZIZ = liveHostSocial;
            this.LIZ = listener;
        }
    }

    public static UrlModel LJ(IImageModel iImageModel) {
        if (iImageModel == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(iImageModel.getUrls());
        urlModel.setHeight(Integer.valueOf(iImageModel.getHeight()));
        urlModel.setWidth(Integer.valueOf(iImageModel.getWidth()));
        urlModel.setUri(iImageModel.getUri());
        return urlModel;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final Observable<Boolean> inviteFriendByCallingPush(Map<String, Object> queryMap) {
        Observable<InviteFriendResp> observableInviteFriend;
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        InterfaceC2251081Cwx interfaceC2251081CwxLIZJ = LIZJ();
        if (interfaceC2251081CwxLIZJ != null && (observableInviteFriend = interfaceC2251081CwxLIZJ.inviteFriend(queryMap)) != null) {
            return observableInviteFriend.map(new AFunctionS479S0100000_48((Function1) AFLambdaS397S0000000_39.get$arr$(223), 18));
        }
        return null;
    }

    public final class OnInviteClickListenerImpl implements InterfaceC2250911Cwg {
        public final IMiddlewareHostSocial.InviteFriendsConfig.Listener LIZ;
        public final /* synthetic */ LiveHostSocial LIZIZ;

        public OnInviteClickListenerImpl(LiveHostSocial liveHostSocial, IMiddlewareHostSocial.InviteFriendsConfig.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LIZIZ = liveHostSocial;
            this.LIZ = listener;
        }

        @Override // X.InterfaceC2250911Cwg
        public final void LIZ(View view, C2250901Cwf user) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(user, "user");
            this.LIZ.onInvite(CollectionsKt__CollectionsJVMKt.listOf(new InviteSimpleUserDelegate(user)), new ALambdaS984S0100000_48(this.LIZIZ, 34));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void tryOpenVideoCommentPanel(Fragment fragment, C0C7X c0c7x) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(null, "params");
        FriendRoomCommentMobParams.newBuilder();
        throw null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void handleSyncInfo(String str, Long l) {
        if (l != null) {
            l.longValue();
            C148W messageService = FeedLiveShareServiceImpl.LJIIL().getMessageService();
            if (messageService != null) {
                messageService.LIZ(str);
            }
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    public final void showInviteFriendActivity(Context context, Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> configAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        InterfaceC2251081Cwx interfaceC2251081CwxLIZJ = LIZJ();
        if (interfaceC2251081CwxLIZJ != null) {
            interfaceC2251081CwxLIZJ.LJIIJ(LIZIZ(configAction), context);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    public final void showInviteFriendsDialog(Context context, Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> configAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        InterfaceC2251081Cwx interfaceC2251081CwxLIZJ = LIZJ();
        if (interfaceC2251081CwxLIZJ != null) {
            interfaceC2251081CwxLIZJ.LJIILL(LIZIZ(configAction), context);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void updateFriendInviteStatus(Context context, String userId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        C2251161Cx5 c2251161Cx5 = new C2251161Cx5();
        c2251161Cx5.LIZ = userId;
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            familiarInviteService.LIZLLL(context, c2251161Cx5);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final Observable<Boolean> inviteWithCallingPush(Long l, String str) {
        Observable<FlsInviteFriendResp> observableInviteWithCallingPush = C14BS.LIZIZ.LJFF().inviteWithCallingPush(l, str);
        if (observableInviteWithCallingPush != null) {
            return observableInviteWithCallingPush.map(new AFunctionS479S0100000_48((Function1) AFLambdaS359S0000000_7.get$arr$(328), 18));
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void inviteWithIMMsg(String str, boolean z, C0C7V c0c7v) {
        C14BS.LIZIZ.LJFF().LIZ(str, z, null);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    public final void inviteFriendsByIM(Context context, List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> friendUidList, Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> configAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(friendUidList, "friendUidList");
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        InterfaceC2251081Cwx interfaceC2251081CwxLIZJ = LIZJ();
        if (interfaceC2251081CwxLIZJ != null) {
            Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(friendUidList), AFLambdaS407S0000000_48.get$arr$(89));
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            interfaceC2251081CwxLIZJ.LJIILJJIL(context, SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.map(sequenceFilter, AFLambdaS407S0000000_48.get$arr$(90))), LIZIZ(configAction));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void makeToastWhenNotShow(Context context, Throwable throwable, String userId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (throwable instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) throwable;
            if (apiServerException.getErrorCode() == 3002124 && !TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                DmtToast.makeNeutralToast(context, apiServerException.getErrorMsg()).show();
            } else {
                if (apiServerException.getErrorCode() != 2577 || TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                    return;
                }
                updateFriendInviteStatus(context, userId);
                DmtToast.makeNeutralToast(context, apiServerException.getErrorMsg()).show();
            }
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    public final void inviteFriendByIM(Context context, IBaseUser user, Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> configAction) {
        int followStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        InterfaceC2251081Cwx interfaceC2251081CwxLIZJ = LIZJ();
        if (interfaceC2251081CwxLIZJ != null) {
            C2250901Cwf c2250901Cwf = new C2250901Cwf();
            String idString = user.getIdString();
            Intrinsics.checkNotNullParameter(idString, "<set-?>");
            c2250901Cwf.LIZ = idString;
            C2251091Cwy c2251091Cwy = new C2251091Cwy();
            c2251091Cwy.LJJ(user.getIdString());
            c2251091Cwy.LJIJJLI(user.getNickName());
            c2251091Cwy.LJIJI(LJ(user.getAvatarThumb()));
            c2251091Cwy.LJIJ(LJ(user.getAvatarLarge()));
            c2251091Cwy.LJIILLIIL(LJ(user.getAvatarMedium()));
            c2251091Cwy.LJIIZILJ(LJ(user.getAvatarLarge()));
            IFollowInfo followInfo = user.getFollowInfo();
            if (followInfo != null) {
                followStatus = (int) followInfo.getFollowStatus();
            } else {
                followStatus = 0;
            }
            c2251091Cwy.LJIJJ(followStatus);
            c2251091Cwy.LJIL(user.getSecUid());
            c2250901Cwf.LIZJ = c2251091Cwy;
            interfaceC2251081CwxLIZJ.LJIIZILJ(context, c2250901Cwf, LIZIZ(configAction));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final void inviteFriendByIm(Context context, String str, Boolean bool, Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> configAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        InterfaceC2251081Cwx interfaceC2251081CwxLIZJ = LIZJ();
        if (interfaceC2251081CwxLIZJ != null) {
            interfaceC2251081CwxLIZJ.LJIIIIZZ(context, str, bool, LIZIZ(configAction));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    @Deprecated(message = "经确认，该方法不会再调用，这里的相关建群埋点逻辑可不再维护")
    public final void createCommonGroup(Context context, String anchorID, int i, Map<String, String> map, Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorID, "anchorID");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        IExternalGroupService groupService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService();
        CreateGroupParams createGroupParams = new CreateGroupParams();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(anchorID);
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(C0G0D.LJII(StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.next()))));
        }
        createGroupParams.addUserIdList(arrayList);
        Map<String, String> extParams = createGroupParams.getExtParams();
        if (map == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"anchor_id\": ");
            sb.append(anchorID);
            sb.append(",\"source_scene\":");
            sb.append(i);
            sb.append('}');
            map = MapsKt__MapsKt.mapOf(TuplesKt.to("linkmic_group", StringBuilderCache.release(sb)), TuplesKt.to("group_create_type", "7"));
        }
        extParams.putAll(map);
        createGroupParams.setCallbackForOut(new ALambdaS600S0200000_24(context, (Context) onSuccess, (Function1<? super String, Unit>) 9));
        groupService.LJIIIZ(createGroupParams);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    public final C0C7Z loadAtFriends(Context context, long j, long j2, int i, String groupId, InterfaceC312590C7a interfaceC312590C7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        final InterfaceC1062900den interfaceC1062900denLIZJ = MentionService.INSTANCE.LIZJ(1, 1, groupId, new IMentionView(this) { // from class: X.0djJ
            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void initView() {
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void loadDefaultUsers() {
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void onDestroy() {
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void onSearchKeyChanged(String oldSearchKey, String newSearchKey) {
                Intrinsics.checkNotNullParameter(oldSearchKey, "oldSearchKey");
                Intrinsics.checkNotNullParameter(newSearchKey, "newSearchKey");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void onUserListLoadComplete(String keyword, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void onUserListLoading(String keyword, boolean z) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void refreshItem(SummonFriendItem summonFriendItem) {
                Intrinsics.checkNotNullParameter(summonFriendItem, "summonFriendItem");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void refreshItemByUid(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void showDefaultUserList(SummonFriendList users, boolean z) {
                Intrinsics.checkNotNullParameter(users, "users");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void showFooter() {
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void showSearchUserList(String keyword, SummonFriendList users, boolean z) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(users, "users");
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
            public final void showUserListError(String keyword, int i2) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
            }
        });
        return new C0C7Z(interfaceC1062900denLIZJ) { // from class: X.1Cx6
        };
    }

    @Override // com.bytedance.android.livehostapi.business.IHostSocial
    @Deprecated(message = "经确认，该方法不会再调用，这里的相关建群埋点逻辑可不再维护")
    public final void createCustomGroup(Context context, int i, long[] uidList, Map<String, String> map, Function2<? super String, ? super String, Unit> onSuccess, Function0<Unit> onFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        IExternalGroupService groupService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService();
        CreateGroupParams createGroupParams = new CreateGroupParams();
        createGroupParams.setGroupCreateType(i);
        createGroupParams.addUserIdList(ArraysKt___ArraysKt.toList(uidList));
        Map<String, String> extParams = createGroupParams.getExtParams();
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        extParams.putAll(map);
        createGroupParams.setCallbackForOut(new ALambdaS342S0300000_24(context, (Context) onFailed, (Function0<Unit>) onSuccess, (Function2<? super String, ? super String, Unit>) 5));
        groupService.LJIIIZ(createGroupParams);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    public final void joinKtvGroup(Context context, String conversationID, String conversationShortID, String applyUserID, String anchorID, int i, Map<String, String> map, Function4<? super Integer, ? super Integer, ? super String, ? super Long, Unit> onResult) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(conversationShortID, "conversationShortID");
        Intrinsics.checkNotNullParameter(applyUserID, "applyUserID");
        Intrinsics.checkNotNullParameter(anchorID, "anchorID");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        IExternalGroupService groupService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService();
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(conversationID);
        ((ArrayList) addGroupMemberParams.LIZIZ).add(applyUserID);
        addGroupMemberParams.LJII("LiveHostSocial");
        if (map != null && (string = FormatExtensionKtKt.getString(map, "enter_from")) != null) {
            addGroupMemberParams.LJI(string);
        }
        addGroupMemberParams.LIZ(map);
        addGroupMemberParams.LJII = new ALambdaS920S0100000_36(onResult, (Function4<? super Integer, ? super Integer, ? super String, ? super Long, Unit>) 449);
        groupService.LJIIIIZZ(addGroupMemberParams);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial
    public final void joinCommonGroup(Context context, String conversationID, String conversationShortID, String applyUserID, String anchorID, int i, Map<String, String> map, Function4<? super Integer, ? super Integer, ? super String, ? super Long, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(conversationShortID, "conversationShortID");
        Intrinsics.checkNotNullParameter(applyUserID, "applyUserID");
        Intrinsics.checkNotNullParameter(anchorID, "anchorID");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (map == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"anchor_id\": ");
            sb.append(anchorID);
            sb.append(",\"source_scene\":");
            sb.append(i);
            sb.append('}');
            map = MapsKt__MapsKt.mapOf(TuplesKt.to("linkmic_group", StringBuilderCache.release(sb)), TuplesKt.to("source_type", "15"));
        }
        IExternalGroupService groupService = iIMServiceCreateIIMServicebyMonsterPlugin.getGroupService();
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(conversationID);
        ((ArrayList) addGroupMemberParams.LIZIZ).add(applyUserID);
        addGroupMemberParams.LIZ(C1836420xmP.LIZ(15, NullableExtensionsKt.LIZIZ(StringsKt__StringNumberConversionsKt.toLongOrNull(applyUserID)), null));
        addGroupMemberParams.LIZ(map);
        addGroupMemberParams.LJII = new ALambdaS497S0200000_24(context, (Context) onSuccess, (Function4<? super Integer, ? super Integer, ? super String, ? super Long, Unit>) 123);
        groupService.LJIIIIZZ(addGroupMemberParams);
    }
}
