package kotlin.jvm.internal;

import X.C08NT;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1754620veT;
import X.C1817110xHG;
import X.C1817200xHP;
import X.C1822620xQ9;
import X.C1830420xcj;
import X.C1838650xq0;
import X.C1838840xqJ;
import X.C1839930xs4;
import X.C1842280xvr;
import X.C1842930xwu;
import X.C1845760y1T;
import X.C1848030y58;
import X.C2348771Gq8;
import X.C398590FdG;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1843430xxi;
import X.InterfaceC1843450xxk;
import X.InterfaceC2348781Gq9;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoCreateGroupPanelHelper;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo.HuolongguoChatSearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Action;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ALambdaS1021S0100000_36 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(VoipRoomInfoManager voipRoomInfoManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = voipRoomInfoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(SingleSessionData singleSessionData, int i) {
        super(3);
        this.$t = i;
        this.l0 = singleSessionData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(ShareFeedMorePickerLauncher shareFeedMorePickerLauncher, int i) {
        super(3);
        this.$t = i;
        this.l0 = shareFeedMorePickerLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(MangoCreateGroupPanelHelper mangoCreateGroupPanelHelper, int i) {
        super(3);
        this.$t = i;
        this.l0 = mangoCreateGroupPanelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(SearchShareListAdapter searchShareListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = searchShareListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(HuolongguoChatSearchShareListAdapter huolongguoChatSearchShareListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = huolongguoChatSearchShareListAdapter;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(ContactSelectFragment contactSelectFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = contactSelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(SystemSearchShareListAdapter systemSearchShareListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = systemSearchShareListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(C1838650xq0 c1838650xq0, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1838650xq0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(C1842930xwu c1842930xwu, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1842930xwu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(Handler handler, int i) {
        super(3);
        this.$t = i;
        this.l0 = handler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(Context context, int i) {
        super(3);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(RoomUpdateReason roomUpdateReason, int i) {
        super(3);
        this.$t = i;
        this.l0 = roomUpdateReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1021S0100000_36(BaseSearchableRelationModelV2 baseSearchableRelationModelV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = baseSearchableRelationModelV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        ((Boolean) obj3).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        if (((Boolean) obj3).booleanValue()) {
            ((ContactSelectFragment) aLambdaS1021S0100000_36.l0).PV();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        ((BaseSearchableRelationModelV2) aLambdaS1021S0100000_36.l0).LIZLLL(k, (List) obj2, (Throwable) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        ((BaseSearchableRelationModelV2) aLambdaS1021S0100000_36.l0).LIZLLL(k, (List) obj2, (Throwable) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Context) obj2, "<unused var>");
        ((MangoCreateGroupPanelHelper) aLambdaS1021S0100000_36.l0).LIZ("click_face_to_face");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        byte[] data = (byte[]) obj;
        int iIntValue = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(data, "data");
        Handler handler = (Handler) aLambdaS1021S0100000_36.l0;
        handler.sendMessage(handler.obtainMessage(3, new C1830420xcj(data, iIntValue, jLongValue)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        C1842930xwu c1842930xwu = (C1842930xwu) aLambdaS1021S0100000_36.l0;
        if (c1842930xwu.G) {
            PlatformAbility.LIZIZ.getSecurityCompliance().LJI(new ALambdaS20S0202000_36((C1842930xwu) aLambdaS1021S0100000_36.l0, iIntValue, iIntValue2, view, 2));
        } else {
            c1842930xwu.LLZ(iIntValue, iIntValue2, view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        VoipInfoV2 voipInfoV2;
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (list != null && (voipInfoV2 = (VoipInfoV2) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            C1822620xQ9.LIZLLL(new ALambdaS561S0200000_36(voipInfoV2, (VoipRoomInfoManager) aLambdaS1021S0100000_36.l0, 69));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        InterfaceC1838040xp1 interfaceC1838040xp1;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        ((Number) obj).intValue();
        if (((Boolean) obj3).booleanValue() && (interfaceC1838040xp1 = ((C1838650xq0) aLambdaS1021S0100000_36.l0).LIZ) != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null) {
            interfaceC1838030xp0LIZIZ.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj3;
        SingleSessionData singleSessionData = (SingleSessionData) aLambdaS1021S0100000_36.l0;
        boolean z2 = true;
        if (l != null && l.longValue() == 23) {
            z = true;
        } else {
            z = false;
        }
        singleSessionData.LJIIZILJ = z;
        SingleSessionData singleSessionData2 = (SingleSessionData) aLambdaS1021S0100000_36.l0;
        if (l == null || l.longValue() != 15) {
            z2 = false;
        }
        singleSessionData2.LJIJ = z2;
        ((SingleSessionData) aLambdaS1021S0100000_36.l0).LJIJI = num;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        IMContact it = (IMContact) obj;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ShareFeedMorePickerLauncher) aLambdaS1021S0100000_36.l0).getClass();
        if (Intrinsics.areEqual((Boolean) obj2, Boolean.TRUE)) {
            Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            return C398590FdG.LIZIZ(applicationContext, it, str, C1839930xs4.LIZLLL(it));
        }
        return C1839930xs4.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        Sequence<VoipInfoV2> sequenceFilter2;
        List list = (List) obj;
        if (((Boolean) obj2).booleanValue()) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            RoomUpdateReason reason = (RoomUpdateReason) aLambdaS1021S0100000_36.l0;
            Intrinsics.checkNotNullParameter(reason, "reason");
            VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
            voipRoomInfoManager.getClass();
            if (list != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) != null && (sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, AFLambdaS394S0000000_36.get$arr$(31))) != null && (sequenceFilter2 = SequencesKt___SequencesKt.filter(sequenceFilter, AFLambdaS394S0000000_36.get$arr$(32))) != null) {
                for (VoipInfoV2 voipInfoV2 : sequenceFilter2) {
                    VoipRoomInfoManager.LJ(voipInfoV2.getTrace_info(), "duration_inner_push_real_receive");
                    C1817200xHP.LIZIZ(voipInfoV2.getCall_info(), voipInfoV2.getIndividual(), voipInfoV2.getBiz_info(), voipInfoV2.getTrace_info(), reason);
                    voipRoomInfoManager.LIZ(voipInfoV2, reason, null, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9 A[PHI: r12
      0x00c9: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v5 java.lang.String) binds: [B:54:0x0175, B:25:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS1021S0100000_36 r17, java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1021S0100000_36.invoke$11(kotlin.jvm.internal.ALambdaS1021S0100000_36, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        IMContact item;
        Callback<C1842280xvr> callback;
        String name;
        Callback<C1842280xvr> callback2;
        String name2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 4 && (item = ((HuolongguoChatSearchShareListAdapter) aLambdaS1021S0100000_36.l0).getItem(iIntValue2)) != null) {
            HuolongguoChatSearchShareListAdapter huolongguoChatSearchShareListAdapter = (HuolongguoChatSearchShareListAdapter) aLambdaS1021S0100000_36.l0;
            String str = "";
            if (item instanceof IMConversation) {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                IMConversation iMConversation = (IMConversation) item;
                if (c1838840xqJ.LIZJ().LJIIL(iMConversation.getConversationId())) {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        c1838840xqJ.quit().LJFF(topActivity, false, iMConversation.getConversationId(), new ALambdaS561S0200000_36(huolongguoChatSearchShareListAdapter, item, 150));
                    }
                } else if (c1838840xqJ.LIZJ().LIZIZ(iMConversation.getConversationId())) {
                    Activity topActivity2 = ActivityStack.getTopActivity();
                    if (topActivity2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(topActivity2, R.string.__res_0x7f114d97, 0));
                    }
                } else {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                    EnterRelationParams enterRelationParams = huolongguoChatSearchShareListAdapter.P;
                    if (enterRelationParams != null && (callback2 = enterRelationParams.V) != null) {
                        C1842280xvr c1842280xvr = new C1842280xvr();
                        c1842280xvr.LIZ = SelectGroupChatStatus.SELECT.getValue();
                        if (conversationLJII != null) {
                            String conversationId = conversationLJII.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            c1842280xvr.LIZJ(conversationId);
                            c1842280xvr.LJ(String.valueOf(conversationLJII.getConversationShortId()));
                            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                            if (coreInfo != null && (name2 = coreInfo.getName()) != null) {
                                str = name2;
                            }
                            c1842280xvr.LIZLLL(str);
                            c1842280xvr.LIZIZ(ConversationExtKt.LJJJJ(conversationLJII));
                        }
                        callback2.run(c1842280xvr);
                    }
                    Function1<? super String, Unit> function1 = huolongguoChatSearchShareListAdapter.R;
                    if (function1 != null) {
                        function1.invoke(HuolongguoChatSearchShareListAdapter.ItemType.GROUP.getValue());
                    }
                }
            } else if (item instanceof IMUser) {
                String strLIZJ = C1754620veT.LIZJ(((IMUser) item).getUid());
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(strLIZJ);
                EnterRelationParams enterRelationParams2 = huolongguoChatSearchShareListAdapter.P;
                if (enterRelationParams2 != null && (callback = enterRelationParams2.V) != null) {
                    C1842280xvr c1842280xvr2 = new C1842280xvr();
                    c1842280xvr2.LIZ = SelectGroupChatStatus.SELECT.getValue();
                    c1842280xvr2.LIZJ(strLIZJ);
                    if (conversationLJII2 != null) {
                        c1842280xvr2.LJ(String.valueOf(conversationLJII2.getConversationShortId()));
                        ConversationCoreInfo coreInfo2 = conversationLJII2.getCoreInfo();
                        if (coreInfo2 != null && (name = coreInfo2.getName()) != null) {
                            str = name;
                        }
                        c1842280xvr2.LIZLLL(str);
                        c1842280xvr2.LIZIZ(ConversationExtKt.LJJJJ(conversationLJII2));
                    }
                    callback.run(c1842280xvr2);
                }
                Function1<? super String, Unit> function12 = huolongguoChatSearchShareListAdapter.R;
                if (function12 != null) {
                    function12.invoke(HuolongguoChatSearchShareListAdapter.ItemType.PRIVATE.getValue());
                }
            }
            C08NT c08nt = huolongguoChatSearchShareListAdapter.D;
            if (c08nt != null) {
                c08nt.LIZ(true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1021S0100000_36 aLambdaS1021S0100000_36, Object obj, Object obj2, Object obj3) {
        InterfaceC1843450xxk interfaceC1843450xxk;
        final List<? extends SharePackage> list;
        List<? extends SharePackage> list2;
        IMContact item;
        String strLJIIL;
        UrlModel urlModel;
        String uri;
        SharePackage sharePackageSl1;
        Bundle extras;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        final View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Serializable serializable = null;
        if (iIntValue != 4) {
            if (iIntValue == 6 && (item = ((SystemSearchShareListAdapter) aLambdaS1021S0100000_36.l0).getItem(iIntValue2)) != null) {
                SystemSearchShareListAdapter systemSearchShareListAdapter = (SystemSearchShareListAdapter) aLambdaS1021S0100000_36.l0;
                C1744080vNT.LJI(view, item, LinkScene.OUT_SHARE);
                InterfaceC1843450xxk interfaceC1843450xxk2 = systemSearchShareListAdapter.R;
                if (interfaceC1843450xxk2 != null) {
                    interfaceC1843450xxk2.LIZIZ();
                }
                InterfaceC1843430xxi interfaceC1843430xxi = systemSearchShareListAdapter.Q;
                if (interfaceC1843430xxi != null) {
                    interfaceC1843430xxi.x3();
                }
                systemSearchShareListAdapter.S.put("enter_from", "system_share_panel");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                LifecycleOwner lifecycleOwner = systemSearchShareListAdapter.y;
                boolean z = lifecycleOwner instanceof FragmentActivity;
                T t2 = lifecycleOwner;
                if (!z || lifecycleOwner == null) {
                    Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                    boolean z2 = activityLIZIZ instanceof FragmentActivity;
                    t2 = activityLIZIZ;
                    if (!z2) {
                        t2 = 0;
                    }
                }
                objectRef.element = t2;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "system_share_panel");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter", "com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter", "mobClickPostScript", "()V", "0");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                IMContact item2 = systemSearchShareListAdapter.getItem(iIntValue2);
                String str = "";
                if (item2 == null) {
                    strLJIIL = "";
                } else {
                    strLJIIL = C1729700v0H.LJIIL(item2);
                }
                sb.append(strLJIIL);
                sb.append(' ');
                String strRelease = StringBuilderCache.release(sb);
                UrlModel urlModel2 = new UrlModel();
                String[] strArr = new String[1];
                SearchShareListViewModel searchShareListViewModelLLLZZ = systemSearchShareListAdapter.LLLZZ();
                if (searchShareListViewModelLLLZZ != null && (sharePackageSl1 = searchShareListViewModelLLLZZ.sl1()) != null && (extras = sharePackageSl1.getExtras()) != null) {
                    serializable = extras.getSerializable("video_cover");
                }
                if ((serializable instanceof UrlModel) && (urlModel = (UrlModel) serializable) != null && (uri = urlModel.getUri()) != null) {
                    str = uri;
                }
                strArr[0] = str;
                urlModel2.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strArr));
                C1848030y58 c1848030y58 = new C1848030y58(strRelease, urlModel2);
                c1848030y58.LJFF = systemSearchShareListAdapter.S;
                if (objectRef.element != 0) {
                    IMInternalProxy.get().getShareService().LJJLIIIJILLIZJL((FragmentActivity) objectRef.element, c1848030y58, item, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter$mActionListenerProxy$1$3$1$1
                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public boolean onPreShare(SharePackage sharePackage) {
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                            View view2 = view;
                            final Ref.ObjectRef<FragmentActivity> objectRef2 = objectRef;
                            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.08dK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    objectRef2.element.onBackPressed();
                                }
                            }, 50L);
                            return true;
                        }
                    });
                }
            }
        } else {
            SearchShareListViewModel searchShareListViewModelLLLZZ2 = ((SystemSearchShareListAdapter) aLambdaS1021S0100000_36.l0).LLLZZ();
            if (searchShareListViewModelLLLZZ2 != null && (list2 = searchShareListViewModelLLLZZ2.x) != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    C1744080vNT.LJI(view, it.next(), LinkScene.OUT_SHARE);
                }
            }
            final IMContact item3 = ((SystemSearchShareListAdapter) aLambdaS1021S0100000_36.l0).getItem(iIntValue2);
            if (item3 != null) {
                final SystemSearchShareListAdapter systemSearchShareListAdapter2 = (SystemSearchShareListAdapter) aLambdaS1021S0100000_36.l0;
                if (systemSearchShareListAdapter2.LLLZIL(item3) && ((interfaceC1843450xxk = systemSearchShareListAdapter2.R) == null || interfaceC1843450xxk.LIZ())) {
                    SearchShareListViewModel searchShareListViewModelLLLZZ3 = systemSearchShareListAdapter2.LLLZZ();
                    if (searchShareListViewModelLLLZZ3 != null && (list = searchShareListViewModelLLLZZ3.x) != null && !list.isEmpty()) {
                        if (systemSearchShareListAdapter2.P.getContext() != null) {
                            new C2348771Gq8(systemSearchShareListAdapter2.P.getContext(), new InterfaceC2348781Gq9() { // from class: com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter$sendMsg$1
                                @Override // X.InterfaceC2348781Gq9
                                public final void sendMsg() {
                                    SearchShareListViewModel searchShareListViewModelLLLZZ4 = systemSearchShareListAdapter2.LLLZZ();
                                    if (searchShareListViewModelLLLZZ4 != null) {
                                        searchShareListViewModelLLLZZ4.ol1(item3);
                                    }
                                    Ref.IntRef intRef = new Ref.IntRef();
                                    C1845760y1T.LIZJ(new Callback() { // from class: X.038T
                                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                                        public final /* bridge */ /* synthetic */ void run(Object obj4) {
                                        }
                                    }, null, "", CollectionsKt__CollectionsJVMKt.listOf(item3), list, false).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS259S0300000_36(intRef, (Ref.IntRef) list, (List<? extends SharePackage>) systemSearchShareListAdapter2, (SystemSearchShareListAdapter) 17), 74), new AConsumerS123S0100000_36((Function1) new ALambdaS259S0300000_36(systemSearchShareListAdapter2, (SystemSearchShareListAdapter) list, (List<? extends SharePackage>) intRef, (Ref.IntRef) 18), 74), new Action() { // from class: X.0xxm
                                        @Override // io.reactivex.functions.Action
                                        public final void run() {
                                        }
                                    });
                                }
                            }).sendMsg();
                        } else {
                            IMLog.LIZJ("fragment.context is null");
                        }
                    } else {
                        IMLog.LIZJ("sharePackages is null or empty");
                    }
                    InterfaceC1843430xxi interfaceC1843430xxi2 = systemSearchShareListAdapter2.Q;
                    if (interfaceC1843430xxi2 != null) {
                        interfaceC1843430xxi2.w();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
