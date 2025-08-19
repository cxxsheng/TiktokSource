package com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone;

import X.C09DG;
import X.C09DI;
import X.C0MOY;
import X.C1710270uUw;
import X.C1712890uZA;
import X.C1716250uea;
import X.C1716270uec;
import X.C1716850ufY;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1866710yZG;
import X.InterfaceC1716320ueh;
import X.InterfaceC1725570utc;
import X.InterfaceC1754480veF;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.milestone.MileStoneResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MileStoneViewModel extends ViewModel implements InterfaceC1725570utc, Observer<InfoOtherResponse>, InterfaceC1716320ueh, ByteXGenericLifecycleObserver {
    public static final List<Pair<Integer, String>> l = CollectionsKt__CollectionsKt.mutableListOf(new Pair(1, "a:s_milestone_birthday_wish_msg"), new Pair(3, "a:milestone_live_anniversary_wish"), new Pair(2, "a:s_milestone_fans_count_wish_msg"), new Pair(4, "a:s_milestone_group_owner_identity_single"), new Pair(5, "a:s_milestone_group_owner_identity_manage"));
    public boolean c;
    public boolean d;
    public Pair<String, String> e;
    public C1716250uea f;
    public boolean i;
    public final String a = "";
    public int b = -1;
    public long g = -1;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(253));
    public String j = "";
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(680));

    @Override // X.InterfaceC1716320ueh
    public final void HT(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return 1;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        this.b = -1;
        this.c = false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InfoOtherResponse rsp = (InfoOtherResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        MileStoneResponse mileStoneResponseLJLJL = rsp.LJLJL();
        if (mileStoneResponseLJLJL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the mileStoneResponse is ");
            sb.append(rsp);
            IMLog.i(StringBuilderCache.release(sb));
            if (mileStoneResponseLJLJL.LJJLIIIJLJLI() != null) {
                ((LiveData) this.k.getValue()).postValue(mileStoneResponseLJLJL.LJJLIIIJLJLI());
            }
        }
    }

    @Override // X.InterfaceC1725570utc
    public final boolean yC(C09DI params) {
        InfoOtherResponse infoOtherResponse;
        MileStoneResponse mileStoneResponseLJLJL;
        Intrinsics.checkNotNullParameter(params, "params");
        if ((params instanceof C1716270uec) && (infoOtherResponse = ((C1716270uec) params).LIZIZ) != null && (mileStoneResponseLJLJL = infoOtherResponse.LJLJL()) != null && mileStoneResponseLJLJL.LJJLIIIJLLLLLLLZ() != null) {
            MileStoneResponse mileStoneResponseLJLJL2 = infoOtherResponse.LJLJL();
            Intrinsics.checkNotNull(mileStoneResponseLJLJL2);
            this.f = mileStoneResponseLJLJL2.LJJLIIIJLLLLLLLZ();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1716320ueh
    public final Map<String, String> da0(Conversation conversation) {
        int i;
        String str;
        Map<String, String> localExt;
        String str2;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.d && (i = this.b) != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str = "";
                            } else {
                                str = "a:s_milestone_group_owner_identity_manage";
                            }
                        } else {
                            str = "a:s_milestone_group_owner_identity_single";
                        }
                    } else {
                        str = "a:milestone_live_anniversary_wish";
                    }
                } else {
                    str = "a:s_milestone_fans_count_wish_msg";
                }
            } else {
                str = "a:s_milestone_birthday_wish_msg";
            }
            if (str.length() > 0 && (localExt = conversation.getLocalExt()) != null && (str2 = localExt.get(str)) != null && str2.length() > 0) {
                return MapsKt__MapsKt.mutableMapOf(new Pair(str, ""));
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1(final int i, SessionInfo sessionInfo) {
        Integer numValueOf;
        LiveData<C1716850ufY> liveDataRefMsgEvent;
        C1716850ufY value;
        final EditingMsgApi editingMsgApi = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (sessionInfo != null) {
            numValueOf = Integer.valueOf(sessionInfo.getChatType());
        } else {
            numValueOf = null;
        }
        if (ImInputDrawerExp.LIZ(numValueOf)) {
            final RefMsgApi refMsgApiLIZIZ = C1710270uUw.LIZIZ(null);
            boolean z = true;
            if (refMsgApiLIZIZ == null || (liveDataRefMsgEvent = refMsgApiLIZIZ.refMsgEvent()) == null || (value = liveDataRefMsgEvent.getValue()) == null || !value.a) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            final Object[] objArr4 = objArr == true ? 1 : 0;
            C0MOY.LJFF(boolValueOf, null, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel$replyFans$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    if (bool.booleanValue()) {
                        RefMsgApi refMsgApi = refMsgApiLIZIZ;
                        if (refMsgApi != null) {
                            refMsgApi.clear(true);
                        }
                        EditingMsgApi editingMsgApi2 = editingMsgApi;
                        if (editingMsgApi2 != null) {
                            editingMsgApi2.clear(true);
                        }
                        QuickReplyApi quickReplyApi = objArr3;
                        if (quickReplyApi != null) {
                            quickReplyApi.clear(true);
                        }
                        InputDrawerApi inputDrawerApi = objArr4;
                        if (inputDrawerApi != null) {
                            inputDrawerApi.clearInputMayHint(null);
                        }
                    }
                    this.getClass();
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        new ALambdaS178S0101000_34(this, i, 18);
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        int iIntValue;
        List<String> listLJI;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1716250uea c1716250uea = this.f;
        if (c1716250uea != null) {
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = this.a;
            C1712890uZA c1712890uZA = FansGroupMileStoneContent.Companion;
            int i = this.b;
            String mileStoneType4Log = this.j;
            long j = this.g;
            c1712890uZA.getClass();
            Intrinsics.checkNotNullParameter(mileStoneType4Log, "mileStoneType4Log");
            FansGroupMileStoneContent fansGroupMileStoneContent = new FansGroupMileStoneContent();
            Integer numLJFF = c1716250uea.LJFF();
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = 0;
            }
            fansGroupMileStoneContent.setCardTitle(c1716250uea.LJ());
            fansGroupMileStoneContent.setCardHint(c1716250uea.LIZLLL());
            fansGroupMileStoneContent.setType(99920 + iIntValue);
            if (iIntValue == 1 && (listLJI = c1716250uea.LJI()) != null && (!listLJI.isEmpty())) {
                fansGroupMileStoneContent.setWishTextList(c1716250uea.LJI());
            }
            if (c1716250uea.LIZ() != null) {
                fansGroupMileStoneContent.setAvatarDecor(c1716250uea.LIZ());
            }
            fansGroupMileStoneContent.setMileStoneInfoIcon(c1716250uea.LIZIZ());
            fansGroupMileStoneContent.setMileStoneInfoText(c1716250uea.LIZJ());
            fansGroupMileStoneContent.setMileStoneType(i);
            fansGroupMileStoneContent.setMileStoneType4Log(mileStoneType4Log);
            fansGroupMileStoneContent.setExpiredTime(j);
            c1743650vMmLIZIZ.LJIIJ(fansGroupMileStoneContent);
            c1743650vMmLIZIZ.LJIIIZ(new InterfaceC1754480veF() { // from class: X.0ueb
                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                }

                @Override // X.InterfaceC1754480veF
                public final void LIZJ(Conversation conversation, List<Message> list) {
                    Pair<String, String> pair = this.LIZ.e;
                    if (pair != null && conversation != null) {
                        String conversationId = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
                        String first = pair.getFirst();
                        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
                        String second = pair.getSecond();
                        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
                        conversationModelImplLIZ.LJIJ(first, second, null, true);
                    }
                }
            });
        }
    }

    public final void Yk1(int i, Message message, String str) {
        String str2;
        if (message == null || str == null || ((Set) this.h.getValue()).contains(message.getUuid()) || i == -1) {
            return;
        }
        switch (i) {
            case 99921:
                str2 = "group_word_bless_card_show";
                break;
            case 99922:
                str2 = "group_emoji_bless_card_show";
                break;
            case 99923:
                str2 = "group_fans_bless_card_show";
                break;
            default:
                str2 = "";
                break;
        }
        if (str2.length() > 0) {
            HashMap map = new HashMap();
            map.put("show_type", str);
            C1866710yZG.LJFF(str2, map);
            Set set = (Set) this.h.getValue();
            String uuid = message.getUuid();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
            set.add(uuid);
        }
    }
}
