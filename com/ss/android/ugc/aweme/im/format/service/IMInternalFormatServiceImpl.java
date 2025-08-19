package com.ss.android.ugc.aweme.im.format.service;

import O.O;
import X.C0FF8;
import X.C0MXR;
import X.C0MYF;
import X.C1704980uMP;
import X.C1706360uOd;
import X.C1706430uOk;
import X.C1708080uRP;
import X.C1711350uWg;
import X.C1711360uWh;
import X.C1718920uit;
import X.C1719870ukQ;
import X.C1723450uqC;
import X.C1728470uyI;
import X.C1732790v5G;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1751770vZs;
import X.C1754620veT;
import X.C1866710yZG;
import X.C1891780zDh;
import X.C2202641B2l;
import X.C2202681B2p;
import X.C2250831CwY;
import X.C2279121E2p;
import X.C579320Mh5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1709500uTh;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1746800vRr;
import Y.ACListenerS71S0100000_34;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatapi.typer.TyperScene;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMFormatBrandAdEnableSetting;
import com.ss.android.ugc.aweme.im.abtest.ImUseUnifyTyper;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike.AIMsgSugLoadingView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverCellLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.abtest.IMFormatChatRoomComposeExp;
import com.ss.android.ugc.aweme.im.format.abtest.IMFormatStreamTyperAB;
import com.ss.android.ugc.aweme.im.format.abtest.IMSingleFormatEnableFilterSelfBotWithOwnerSetting;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.HalfFormatSingleChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowApi;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatAIMsgGuidanceView;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class IMInternalFormatServiceImpl implements IIMInternalFormatService {
    public static volatile IMInternalFormatServiceImpl LIZIZ;
    public final ILiveOuterService LIZ = LiveOuterService.LLLLLLIL();

    public static IMInternalFormatServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (IMInternalFormatServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMInternalFormatServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final Object providePrivateConfig() {
        return new IPrivateConfig() { // from class: X.0uj9
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final int LIZIZ() {
                return 7;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZLLL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJFF() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJI() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJII() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIIZ(SessionInfo sessionInfo) {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIJJI(int i) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILJJIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final Set<Long> LIZ() {
                return SetsKt__SetsJVMKt.setOf(34L);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJ(long j) {
                return LIZ().contains(Long.valueOf(j));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final boolean isSingleFormatEnableFilterSelfBotWithOwner() {
        return ((Boolean) IMSingleFormatEnableFilterSelfBotWithOwnerSetting.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final boolean isBlockSingleFormatChat() {
        boolean z;
        int intValue = SettingsManager.getInstance().getIntValue("im_single_format_enable", -1);
        if (intValue == -1) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
        } else {
            if (intValue != 1) {
                z = false;
            }
            return !z;
        }
        z = true;
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final boolean isSingleFormatAdaptEnable() {
        int intValue = SettingsManager.getInstance().getIntValue("im_single_format_enable", -1);
        if (intValue == -1) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
        } else if (intValue != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final boolean checkFormatImEnterSwitch() {
        IFormatSDKService formatSDKService = this.LIZ.getLive().getFormatSDKService();
        if (formatSDKService != null && formatSDKService.checkFormatImEnterSwitch()) {
            return true;
        }
        C1745020vOz.LJIIIIZZ(C1891780zDh.LIZ(), "暂时无法访问，请稍后再试", 0, 12);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final InterfaceC1746800vRr getIMFormatStreamTyperServcie() {
        if (!((Boolean) ImUseUnifyTyper.LIZ.getValue()).booleanValue()) {
            IMLog.e("IMInternalFormatServiceImpl", "ImUseUnifyTyper is false");
            return null;
        }
        Lazy lazy = IMFormatStreamTyperAB.LIZ;
        C1719870ukQ c1719870ukQ = (C1719870ukQ) lazy.getValue();
        if (c1719870ukQ != null && (c1719870ukQ.LIZIZ() != null || c1719870ukQ.LIZLLL() != null || c1719870ukQ.LIZ() != null || c1719870ukQ.LIZJ() != null)) {
            IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
            if (iFormatOuterServiceLJIIIIZZ != null) {
                iFormatOuterServiceLJIIIIZZ.LIZIZ();
                final C2279121E2p c2279121E2p = C2279121E2p.LIZ;
                if (c2279121E2p != null) {
                    final C1719870ukQ c1719870ukQ2 = (C1719870ukQ) lazy.getValue();
                    if (c1719870ukQ2 == null) {
                        return null;
                    }
                    return new InterfaceC1746800vRr() { // from class: X.1E2g
                        @Override // X.InterfaceC1746800vRr
                        public final void LIZ(Message message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                        }

                        @Override // X.InterfaceC1746800vRr
                        public final void LJ(Message message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            c2279121E2p.LIZLLL(String.valueOf(message.getMsgId()));
                        }

                        @Override // X.InterfaceC1746800vRr
                        public final void LIZLLL(Message message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            String strValueOf = String.valueOf(message.getMsgId());
                            C1E2I c1e2iLIZIZ = c1719870ukQ2.LIZIZ();
                            if (c1e2iLIZIZ != null) {
                                InterfaceC2279041E2h interfaceC2279041E2h = c2279121E2p;
                                TyperScene.Companion.getClass();
                                interfaceC2279041E2h.LJ(new C2278741E1d(strValueOf, C2279021E2f.LIZ()), new C2279051E2i(c1e2iLIZIZ));
                                return;
                            }
                            C1719890ukS c1719890ukSLIZLLL = c1719870ukQ2.LIZLLL();
                            if (c1719890ukSLIZLLL != null) {
                                InterfaceC2279041E2h interfaceC2279041E2h2 = c2279121E2p;
                                TyperScene.Companion.getClass();
                                interfaceC2279041E2h2.LIZ(new C2278741E1d(strValueOf, C2279021E2f.LIZ()), new C2279091E2m(c1719890ukSLIZLLL));
                                return;
                            }
                            C2279151E2s c2279151E2sLIZ = c1719870ukQ2.LIZ();
                            if (c2279151E2sLIZ != null) {
                                InterfaceC2279041E2h interfaceC2279041E2h3 = c2279121E2p;
                                TyperScene.Companion.getClass();
                                interfaceC2279041E2h3.LJFF(new C2278741E1d(strValueOf, C2279021E2f.LIZ()), new C2279071E2k(c2279151E2sLIZ));
                            } else {
                                C1719880ukR c1719880ukRLIZJ = c1719870ukQ2.LIZJ();
                                if (c1719880ukRLIZJ != null) {
                                    InterfaceC2279041E2h interfaceC2279041E2h4 = c2279121E2p;
                                    TyperScene.Companion.getClass();
                                    interfaceC2279041E2h4.LIZIZ(new C2278741E1d(strValueOf, C2279021E2f.LIZ()), new C2279081E2l(c1719880ukRLIZJ));
                                }
                            }
                        }

                        @Override // X.InterfaceC1746800vRr
                        public final void LIZJ(Message message, final InterfaceC1746860vRx callBack) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(callBack, "callBack");
                            c2279121E2p.LIZJ(String.valueOf(message.getMsgId()), new InterfaceC2279161E2t() { // from class: X.0vRy
                                @Override // X.InterfaceC2279161E2t
                                public final void LIZ() {
                                    callBack.LIZ();
                                }

                                @Override // X.InterfaceC2279161E2t
                                public final void LIZIZ() {
                                    callBack.LIZIZ();
                                }

                                @Override // X.InterfaceC2279161E2t
                                public final void LIZJ() {
                                    callBack.LIZJ();
                                }

                                @Override // X.InterfaceC2279161E2t
                                public final void LIZLLL(C1746880vRz data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    callBack.LIZLLL(data.LIZ, false);
                                }
                            });
                        }

                        @Override // X.InterfaceC1746800vRr
                        public final void LIZIZ(Message message, String sourceText, boolean z, int i, Long l) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(sourceText, "sourceText");
                            c2279121E2p.LJI(String.valueOf(message.getMsgId()), sourceText, z);
                        }
                    };
                }
            }
            IMLog.e("IMInternalFormatServiceImpl", "IFormatOuterService.StreamTyperService is null");
            return null;
        }
        IMLog.e("IMInternalFormatServiceImpl", "IMFormatStreamTyperAB is inValid");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final Object getFormatAIComponentDelegate(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return new C1706360uOd(itemView);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final String getFormatQuerySource(String str) {
        C1711360uWh.LIZ.getClass();
        return C1711360uWh.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final int getFollowStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormatTitleFollowApi formatTitleFollowApi = (FormatTitleFollowApi) RipsDslKt.getRipsService(context, FormatTitleFollowApi.class, RipsScene.ChatRoom);
        if (formatTitleFollowApi != null) {
            return formatTitleFollowApi.getFollowStatus();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final Bundle getFormatCommonLogParams(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) RipsDslKt.getRipsService(context, FormatLoggerServiceLogic.class, RipsScene.ChatRoom);
        if (formatLoggerServiceLogic != null) {
            return formatLoggerServiceLogic.LJIILLIIL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void launchPrivacyPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IFormatSDKService formatSDKService = this.LIZ.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatSDKService.launchPrivacyPage(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final Observable<Long> getFormatIdFromBotId(String conversationId) {
        final String str;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        long jLJ = C1754620veT.LJ(conversationId);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null || (localExt = conversationLJII.getLocalExt()) == null || (str = localExt.get("format_id")) == null) {
            str = "";
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Observable<Long> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0237
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Long> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    emitter.onNext(Long.valueOf(Long.parseLong(str)));
                    emitter.onComplete();
                }
            });
            Intrinsics.checkNotNull(observableCreate);
            return observableCreate;
        }
        Observable map = C1751770vZs.LIZ.getFormatIdFromBotId(jLJ).map(new AFunctionS466S0100000_34(AFLambdaS392S0000000_34.get$arr$(232), 12));
        Intrinsics.checkNotNull(map);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final boolean shouldBlockFormatEntry(IMUser iMUser) {
        String aiDoubleAscriptionSecUid;
        boolean z = false;
        if (!IMUserExtKt.LJFF(iMUser, false)) {
            return false;
        }
        if (isBlockSingleFormatChat()) {
            return true;
        }
        if (!((Boolean) IMSingleFormatEnableFilterSelfBotWithOwnerSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (iMUser != null) {
            aiDoubleAscriptionSecUid = iMUser.getAiDoubleAscriptionSecUid();
        } else {
            aiDoubleAscriptionSecUid = null;
        }
        if (!Intrinsics.areEqual(aiDoubleAscriptionSecUid, PlatformAbility.LIZIZ.getAccount().getCurSecUserId())) {
            return false;
        }
        if (iMUser != null && iMUser.isAiDoubleMain()) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldBlockFormatEntry(com.bytedance.im.core.model.Conversation r9) {
        /*
            r8 = this;
            r4 = 0
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILJIL(r9, r4)
            if (r0 == 0) goto Lae
            boolean r0 = r8.isBlockSingleFormatChat()
            r5 = 1
            if (r0 == 0) goto Lf
            return r5
        Lf:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.format.abtest.IMSingleFormatEnableFilterSelfBotWithOwnerSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1e
            return r4
        L1e:
            com.im.platform.PlatformAbility r7 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r7.getAccount()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            com.ss.android.ugc.aweme.profile.model.FormatData r0 = r0.getNowFormatData()
            if (r0 == 0) goto L35
            int r0 = r0.getTeamType()
            if (r0 == 0) goto L35
            return r4
        L35:
            r1 = 0
            java.lang.String r3 = "shouldBlockFormatEntry"
            if (r9 == 0) goto L9b
            com.ss.android.ugc.aweme.im.service.model.IMUser r6 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIILIIL(r9, r3)
            java.util.Map r2 = r9.getLocalExt()
            if (r2 == 0) goto L94
            java.lang.String r0 = "format_owner_id"
            java.lang.Object r2 = r2.get(r0)
            if (r2 == 0) goto L94
            X.0vPb r0 = r7.getAccount()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
        L5c:
            if (r0 == 0) goto Lae
            if (r9 == 0) goto L8b
            java.util.Map r2 = r9.getLocalExt()
            if (r2 == 0) goto L6c
            java.lang.String r0 = "format_is_assistant"
            java.lang.Object r1 = r2.get(r0)
        L6c:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != r5) goto L8b
        L74:
            r4 = 1
        L75:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ConversationWithMe "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r3, r0)
            r0 = r4 ^ 1
            return r0
        L8b:
            if (r6 == 0) goto L75
            boolean r0 = r6.isAiDoubleMain()
            if (r0 != r5) goto L75
            goto L74
        L94:
            if (r6 == 0) goto L9c
            java.lang.String r2 = r6.getAiDoubleAscriptionSecUid()
            goto L9d
        L9b:
            r6 = r1
        L9c:
            r2 = r1
        L9d:
            X.0vPb r0 = r7.getAccount()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r0 = r0.getSecUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            goto L5c
        Lae:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.service.IMInternalFormatServiceImpl.shouldBlockFormatEntry(com.bytedance.im.core.model.Conversation):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final ExViewStub getFormatAiGuidanceView(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FormatAIMsgGuidanceView(viewStub, context);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final ExViewStub getFormatAiLikeView(final ViewStub viewStub, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1706430uOk(viewStub, context) { // from class: X.0uOn
            public View j;
            public TextView k;
            public ImageView l;

            @Override // X.C1706430uOk, com.ss.android.ugc.exview.ExViewStub
            public final void init(View parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                super.init(parentView);
                this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4f);
                this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4g);
                this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4e);
                View view = this.j;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS71S0100000_34(this, 35));
                }
            }

            @Override // X.C1706430uOk
            public final void LJ(View view) {
                Message message;
                String conversationId;
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.g == null || (message = this.h) == null) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
                    return;
                }
                if (!Intrinsics.areEqual(this.f, ProfileManager.VERSION)) {
                    C1708980uSr.LJIJ(message, ProfileManager.VERSION);
                    C1709650uTw c1709650uTw = C1706420uOj.q;
                    SessionInfo sessionInfo = this.g;
                    if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                        conversationId = "";
                    }
                    Message message2 = this.h;
                    c1709650uTw.getClass();
                    C1709650uTw.LIZIZ(message2, conversationId, false);
                    LJII(message, "format_message_like");
                }
            }

            @Override // X.C1706430uOk
            public final void LIZLLL(View view) throws JSONException {
                Message message;
                String conversationId;
                HashMap<String, String> mapLJFF;
                HashMap<String, String> mapLJFF2;
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.g == null || (message = this.h) == null) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
                    return;
                }
                if (Intrinsics.areEqual(this.f, "3")) {
                    C1709650uTw c1709650uTw = C1706420uOj.q;
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Message message2 = this.h;
                    c1709650uTw.getClass();
                    if (C1709650uTw.LIZ(message2, context2)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("feedback_method", "click_feedback");
                        Message message3 = this.h;
                        if (message3 != null && (mapLJFF2 = C1709400uTX.LJFF(message3)) != null) {
                            for (Map.Entry<String, String> entry : mapLJFF2.entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        EventBusWrapper.post(new C1706770uPI(message, "format_feedback_popup", linkedHashMap));
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(this.f, "2")) {
                    C1709650uTw c1709650uTw2 = C1706420uOj.q;
                    Context context3 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    Message message4 = this.h;
                    c1709650uTw2.getClass();
                    boolean zLIZ = C1709650uTw.LIZ(message4, context3);
                    C1708980uSr.LJIJ(message, "3");
                    LJII(message, "format_message_dislike");
                    SessionInfo sessionInfo = this.g;
                    if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                        conversationId = "";
                    }
                    C1709650uTw.LIZIZ(this.h, conversationId, true);
                    if (zLIZ) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("feedback_method", "dislike_feedback");
                        Message message5 = this.h;
                        if (message5 != null && (mapLJFF = C1709400uTX.LJFF(message5)) != null) {
                            for (Map.Entry<String, String> entry2 : mapLJFF.entrySet()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        EventBusWrapper.post(new C1706770uPI(message, "format_feedback_popup", linkedHashMap2));
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.C1706430uOk
            public final void LJI(Message msg, boolean z) {
                String formatEnterFrom;
                SingleSessionInfo singleSessionInfo;
                FormatChatInfo formatRoomInfo;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.LJI(msg, z);
                SessionInfo sessionInfo = this.g;
                if (!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                    formatEnterFrom = "chat";
                }
                new C1711390uWk(sessionInfo, "show", formatEnterFrom, "message_tool_bar").report();
            }

            public final void LJII(Message message, String str) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("press_type", "click");
                HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
                if (mapLJFF != null) {
                    for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                EventBusWrapper.post(new C1706770uPI(message, str, linkedHashMap));
            }

            @Override // X.C1706430uOk
            public final void LIZJ(Message msg, boolean z) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.LIZJ(msg, z);
                if (C558280LoF.LJII(msg.getConversationId())) {
                    ImageView imageView = this.l;
                    if (imageView != null) {
                        imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060eba)));
                    }
                    TextView textView = this.k;
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060eba));
                    }
                    View view = this.j;
                    if (view != null) {
                        view.setBackground(this.a.getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_with_background));
                    }
                } else {
                    ImageView imageView2 = this.l;
                    if (imageView2 != null) {
                        imageView2.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060eba)));
                    }
                    TextView textView2 = this.k;
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060eba));
                    }
                    if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                        View view2 = this.j;
                        if (view2 != null) {
                            view2.setBackground(this.a.getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
                        }
                    } else {
                        View view3 = this.j;
                        if (view3 != null) {
                            view3.setBackground(this.a.getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
                        }
                    }
                }
                if (z) {
                    View view4 = this.j;
                    if (view4 != null) {
                        view4.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view5 = this.j;
                if (view5 == null) {
                    return;
                }
                view5.setVisibility(8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final ExViewStub getFormatAiSugLoadingView(final ViewStub viewStub, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AIMsgSugLoadingView(viewStub, context) { // from class: X.0MXf
            {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void openMyManagerPage(Context context, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        IFormatSDKService formatSDKService = this.LIZ.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatSDKService.openMyManagerPage(context, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void openSugPage(Context context, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        IFormatSDKService formatSDKService = this.LIZ.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatSDKService.openSugPage(context, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final boolean finalIneterceptEnterFormat(Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.isFormatChat()) {
            try {
                if (!checkFormatImEnterSwitch()) {
                    IMLog.e("IMInternalFormatServiceImpl", "进入format开关关闭");
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.se.imi8", "fin3ineenfor", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMLog.e("IMInternalFormatServiceImpl", e.toString());
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void launchFormatFucDesc(Context context, String avatarUid) {
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        if (context == null) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = avatarUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "AIGenerateSourceComponent-onClicked";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS128S1100000_2(context, avatarUid, 9));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void clearFormatConversationHistory(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
        C1751770vZs.LIZ.clearHistory(0L, 0L, conversationId, j).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(230), 83), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(231), 83));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void launchReportView(Context context, long j, Pair<String, String> reportParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        IFormatSDKService formatSDKService = this.LIZ.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatSDKService.launchReportView(context, j, reportParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final Object getFormatCellInteract(final InjectionAware injectionAware, Message msg, Object obj) {
        final C0MYF c0myf;
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!IMFormatBrandAdEnableSetting.LIZ(C1723450uqC.LIZ().LJII(msg.getConversationId())) || !(obj instanceof C0MYF) || (c0myf = (C0MYF) obj) == null) {
            return null;
        }
        return new C579320Mh5(injectionAware, c0myf) { // from class: com.ss.android.ugc.aweme.im.format.service.IMInternalFormatServiceImpl$getFormatCellInteract$1$1
            @Override // X.C579320Mh5
            public final CoverCellLogic LJJLIIIJ(final C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new CoverCellLogic(param) { // from class: com.ss.android.ugc.aweme.im.format.service.IMInternalFormatServiceImpl$getFormatCellInteract$1$1$getCoverCell$1
                    public final FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(getContext(), FormatPlayServiceLogic.class, RipsScene.ChatRoom);

                    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
                        return this.formatPlayServiceLogic;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
                    public void onCreate() {
                        FormatPlayServiceLogic formatPlayServiceLogic;
                        C1711350uWg c1711350uWg;
                        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
                        String value;
                        super.onCreate();
                        Context context = getContext();
                        if (context != null && (formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context, FormatPlayServiceLogic.class, RipsScene.ChatRoom)) != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtBl1 = c1711350uWg.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(new JSONObject(value).optString("chat_extra", ""));
                                if (Intrinsics.areEqual(jSONObject.optString("use_exist_answer", ""), "brand_ad")) {
                                    C2250831CwY.LIZJ("othershow", jSONObject.optJSONObject("extra_img_click_url"));
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.FormatAdUtil", "lads", "org/json/JSONException", ProfileManager.VERSION);
                                Log.e("updateAwemeList", O.C("handle error: ", e.getMessage()));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverCellLogic
                    public void handleClick(View v) {
                        C1711350uWg c1711350uWg;
                        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
                        String value;
                        List<String> stringList;
                        Intrinsics.checkNotNullParameter(v, "v");
                        FormatPlayServiceLogic formatPlayServiceLogic = this.formatPlayServiceLogic;
                        Message currentMessage = getCurrentMessage();
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtBl1 = c1711350uWg.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(new JSONObject(value).optString("chat_extra", ""));
                                if (Intrinsics.areEqual(jSONObject.optString("use_exist_answer", ""), "brand_ad")) {
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_brand_ad");
                                    if (jSONObjectOptJSONObject != null) {
                                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("aweme_id_list");
                                        if (jSONArrayOptJSONArray != null) {
                                            stringList = IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray);
                                        } else {
                                            stringList = null;
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        if (stringList != null) {
                                            Iterator<T> it = stringList.iterator();
                                            while (it.hasNext()) {
                                                Aweme awemeLJI = AwemeService.LJIJI().LJI((String) it.next());
                                                if (awemeLJI != null) {
                                                    Aweme awemeM838clone = awemeLJI.m838clone();
                                                    Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                                                    arrayList.add(awemeM838clone);
                                                }
                                            }
                                        }
                                        if (C1748690vUu.LIZIZ(arrayList)) {
                                            C1732790v5G.LJIIIZ(arrayList);
                                        }
                                    }
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extra_brand_ad");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        jSONObjectOptJSONObject2.optString("refer");
                                    }
                                    C2250831CwY.LIZJ("otherclick", jSONObject.optJSONObject("extra_img_click_url"));
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.FormatAdUtil", "updateAwemeList", "org/json/JSONException", ProfileManager.VERSION);
                                Log.e("updateAwemeList", O.C("handle error: ", e.getMessage()));
                            }
                        }
                        super.handleClick(v);
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final InterfaceC1709500uTh formatInterceptLongClickConfig(final SessionInfo sessionInfo, final Message currentMsg, final BaseContent baseContent, final InterfaceC1709500uTh delegate) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new InterfaceC1709500uTh(sessionInfo, currentMsg, baseContent, delegate) { // from class: X.0uTd
            public final SessionInfo LIZ;
            public final Message LIZIZ;
            public final InterfaceC1709500uTh LIZJ;
            public final boolean LIZLLL;
            public final boolean LJ;

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILL() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIZILJ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJI() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJIFFI() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                if (this.LIZJ.LJIILJJIL() && this.LJ) {
                    return true;
                }
                return false;
            }

            public final boolean LJJII() {
                if (!this.LIZLLL && !CommonExtKt.LJJJLL(this.LIZIZ)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                if (!LJJII() && this.LIZJ.LJIIJJI()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJJ() {
                if (this.LIZJ.LJIJJ() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                if (this.LIZJ.LJIJJLI() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJI() {
                if (!LJJII() && this.LIZJ.LJJI() && this.LJ && !LJJIII()) {
                    return true;
                }
                return false;
            }

            public final boolean LJJIII() {
                SessionInfo sessionInfo2;
                if (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ() || (sessionInfo2 = this.LIZ) == null || sessionInfo2.isConsultChat()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean x0() {
                if (C574420MYb.LIZ(this) && !C1709400uTX.LJIIL(this.LIZIZ)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJI() {
                if (!LJJII() && !this.LIZIZ.isSelf() && C1708980uSr.LJIIIZ(this.LIZIZ) && this.LIZJ.LJI() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJII() {
                if (!LJJII() && !this.LIZIZ.isSelf() && C1708980uSr.LJIIIZ(this.LIZIZ) && this.LIZJ.LJI() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIIZ() {
                SingleSessionInfo singleSessionInfo;
                FormatChatInfo formatRoomInfo;
                if (ABFormatPublishExp.LIZ()) {
                    SessionInfo sessionInfo2 = this.LIZ;
                    if (!(sessionInfo2 instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo2) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || !formatRoomInfo.getBlockFormatPost()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (!LJJII() && this.LIZJ.LJIIL() && this.LJ && !C1709400uTX.LJIIL(this.LIZIZ) && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJ() {
                SessionInfo sessionInfo2;
                if ((!LJIIL() && !LJIILJJIL()) || !this.LIZJ.LJJ()) {
                    return false;
                }
                String[] strArr = C0MWX.LIZ;
                if (ArraysKt___ArraysKt.contains(C0MWX.LIZ, String.valueOf(this.LIZIZ.getMsgType())) || (sessionInfo2 = this.LIZ) == null || sessionInfo2.isConsultChat() || !this.LJ || LJJIII()) {
                    return false;
                }
                return true;
            }

            {
                boolean z;
                String conversationId;
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                this.LIZ = sessionInfo;
                this.LIZIZ = currentMsg;
                this.LIZJ = delegate;
                if (C1709480uTf.LIZ(baseContent) && !currentMsg.isSelf()) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZLLL = z;
                if (sessionInfo == null || !sessionInfo.isGroupChat()) {
                    PrivateConfigManager.LJIIIIZZ(sessionInfo);
                }
                Intrinsics.areEqual(ProfileManager.VERSION, currentMsg.getExt().get("a:disable_ref_msg"));
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                c20433414qfLIZ.LJII(conversationId);
                this.LJ = sessionInfo != null && sessionInfo.isFormatChat();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void launchUserProfile(String avatarUid, Context context, boolean z, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        Intrinsics.checkNotNullParameter(context, "context");
        IFormatSDKService formatSDKService = this.LIZ.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatSDKService.launchUserProfile(avatarUid, context, true, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void bindRootUI(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext, int i, boolean z) {
        RipsUI formatSingleChatRoomRootUI;
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (IMFormatChatRoomComposeExp.LIZ()) {
            new C1718920uit().LIZ(context, ripsJoin, ripsContext);
            return;
        }
        if (z) {
            formatSingleChatRoomRootUI = new HalfFormatSingleChatRoomRootUI(ripsContext);
        } else {
            formatSingleChatRoomRootUI = new FormatSingleChatRoomRootUI(ripsContext);
        }
        ripsJoin.getClass();
        C1728470uyI.LIZ(ripsJoin, formatSingleChatRoomRootUI, R.id.v_k_res_0x7f0a920e, FormatSingleChatRoomRootUI.class, FormatChatRoomRootLogic.class, C1708080uRP.class);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void enterFormat(Context context, long j, long j2, Bundle extraParams, Bundle mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C2202681B2p c2202681B2p = new C2202681B2p(context, j, j2);
        c2202681B2p.LIZLLL = extraParams;
        c2202681B2p.LJ = mobParams;
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ == null) {
            DuxToast.showText(context, "暂时无法访问，请稍后再试");
        } else {
            iFormatOuterServiceLJIIIIZZ.LJI();
            C2202641B2l.LIZ.LIZ(c2202681B2p);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public final void mobFormatEntranceShow(String enterFrom, String enterMethod, String conversationId, String botId, Map<String, String> map) {
        boolean z;
        Map<String, String> localExt;
        String str;
        String str2;
        Map<String, String> localExt2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(botId, "botId");
        map.put("enter_from", enterFrom);
        map.put("enter_method", enterMethod);
        map.put("conversation_id", conversationId);
        map.put("format_digital_human_id", botId);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        String str3 = map.get("format_id");
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str4 = "";
        if (z) {
            if (conversationLJII == null || (localExt2 = conversationLJII.getLocalExt()) == null || (str2 = localExt2.get("format_id")) == null) {
                str2 = "";
            }
            map.put("format_id", str2);
        }
        String str5 = map.get("format_owner_id");
        if (str5 == null || str5.length() == 0) {
            if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null && (str = localExt.get("format_owner_id")) != null) {
                str4 = str;
            }
            map.put("format_owner_id", str4);
        }
        C1866710yZG.LJFF("format_entrance_show", map);
    }
}
