package kotlin.jvm.internal;

import X.C0W5K;
import X.C0W6I;
import X.C21618419cJ;
import X.C778190UXu;
import X.C786380UmH;
import X.C786510UmU;
import X.InterfaceC821540W4n;
import X.ViewOnClickListenerC820510W0o;
import android.app.Activity;
import android.widget.LinearLayout;
import com.bytedance.android.dynamic.UtilsOpenKt;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS97S0400000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S0400000_19 aLambdaS97S0400000_19, Object obj) {
        String source = (String) obj;
        Intrinsics.checkNotNullParameter(source, "source");
        if (((Boolean) ((Function0) aLambdaS97S0400000_19.l0).invoke()).booleanValue()) {
            Function1<String, Unit> function1 = UtilsOpenKt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_room?room_id=");
            sb.append((String) ((Function0) aLambdaS97S0400000_19.l2).invoke());
            sb.append("&enter_from_merge=live_trend&enter_method=video_head");
            function1.invoke(StringBuilderCache.release(sb));
            ((Function1) aLambdaS97S0400000_19.l3).invoke(null);
        } else {
            ((Function1) aLambdaS97S0400000_19.l1).invoke(source);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S0400000_19 aLambdaS97S0400000_19, Object obj) {
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) obj;
        IntegratedLoginViewModel integratedLoginViewModel = (IntegratedLoginViewModel) aLambdaS97S0400000_19.l3;
        integratedLoginViewModel.c = true;
        if (commonRequestResponse != null && commonRequestResponse.LIZ != null && ((BaseAccountLoginFragment) aLambdaS97S0400000_19.l0).f8385t) {
            integratedLoginViewModel.b.setValue(new Pair<>(2, ((IntegratedUser) aLambdaS97S0400000_19.l1).a));
        }
        AccountIntegratedMobUtils.LJIIIZ((BaseAccountLoginFragment) aLambdaS97S0400000_19.l0, commonRequestResponse.data, (HashMap) aLambdaS97S0400000_19.l2);
        BaseAccountLoginFragment baseAccountLoginFragment = (BaseAccountLoginFragment) aLambdaS97S0400000_19.l0;
        JSONObject jSONObject = commonRequestResponse.data;
        HashMap map = (HashMap) aLambdaS97S0400000_19.l2;
        String str = (String) map.get("login_type");
        if (str == null) {
            str = "";
        }
        AccountIntegratedMobUtils.LJIIJ(baseAccountLoginFragment, jSONObject, map, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS97S0400000_19 aLambdaS97S0400000_19, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(((Map) aLambdaS97S0400000_19.l0).values()));
                PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
                LinearLayout linearLayout = (LinearLayout) aLambdaS97S0400000_19.l3;
                pushSettingHelper.getClass();
                PushSettingHelper.LJIIJ(linearLayout, 1);
                C0W6I c0w6i = (C0W6I) aLambdaS97S0400000_19.l1;
                if (c0w6i != null) {
                    c0w6i.sendRequest("receive_push_range", Integer.valueOf(PushSettingHelper.ReceiveType.NONE.getValue()));
                }
                C0W5K c0w5k = (C0W5K) aLambdaS97S0400000_19.l2;
                if (c0w5k != null) {
                    c0w5k.sendRequest(new Object[0]);
                }
            }
        } else {
            PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(((Map) aLambdaS97S0400000_19.l0).values()));
            PushSettingHelper pushSettingHelper2 = PushSettingHelper.LIZ;
            Map map = (Map) aLambdaS97S0400000_19.l0;
            PushSettingHelper.ReceiveType receiveType = PushSettingHelper.ReceiveType.ONLY_FRIEND;
            LinearLayout linearLayout2 = (LinearLayout) map.get(receiveType);
            pushSettingHelper2.getClass();
            PushSettingHelper.LJIIJ(linearLayout2, 1);
            C0W6I c0w6i2 = (C0W6I) aLambdaS97S0400000_19.l1;
            if (c0w6i2 != null) {
                c0w6i2.sendRequest("receive_push_range", Integer.valueOf(receiveType.getValue()));
            }
            C0W5K c0w5k2 = (C0W5K) aLambdaS97S0400000_19.l2;
            if (c0w5k2 != null) {
                c0w5k2.sendRequest(new Object[0]);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS97S0400000_19 aLambdaS97S0400000_19, Object obj) {
        Long lValueOf;
        Long lValueOf2;
        Aweme awemeLJJIJLIJ;
        Aweme awemeLJJIJLIJ2;
        User author;
        String authorUid;
        User author2;
        User author3;
        List<UserLiveStatus> listLIZIZ;
        User author4;
        CheckUserLiveStatusResponse resp = (CheckUserLiveStatusResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        Aweme awemeLJJIJLIJ3 = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ();
        Long lValueOf3 = null;
        if (awemeLJJIJLIJ3 != null && (author4 = awemeLJJIJLIJ3.getAuthor()) != null) {
            lValueOf = Long.valueOf(author4.roomId);
        } else {
            lValueOf = null;
        }
        List list = (List) aLambdaS97S0400000_19.l1;
        FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((CoCreatorStruct) it.next()).uid;
            if (str != null) {
                C21618419cJ.LJIILIIL(feedCocreatorsNewStyleThreePresenter.LJJIJLIJ(), str);
            }
        }
        List<C778190UXu> data = resp.getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : data) {
            C778190UXu c778190UXu = (C778190UXu) obj2;
            if (c778190UXu != null && c778190UXu.LIZ() == 2) {
                arrayList.add(obj2);
            }
        }
        Aweme aweme = (Aweme) aLambdaS97S0400000_19.l0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C778190UXu c778190UXu2 = (C778190UXu) it2.next();
            if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
                for (UserLiveStatus userLiveStatus : listLIZIZ) {
                    C21618419cJ.LJIIZILJ(aweme, String.valueOf(userLiveStatus.LIZLLL()), userLiveStatus.LIZJ(), Integer.valueOf(userLiveStatus.getLiveStatus()), 16);
                }
            }
        }
        Aweme awemeLJJIJLIJ4 = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (author3 = awemeLJJIJLIJ4.getAuthor()) != null) {
            lValueOf2 = Long.valueOf(author3.roomId);
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2) && (awemeLJJIJLIJ = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ()) != null && awemeLJJIJLIJ.getAuthorUid() != null && (awemeLJJIJLIJ2 = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ()) != null && (author = awemeLJJIJLIJ2.getAuthor()) != null && Long.valueOf(author.roomId) != null) {
            LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
            FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter2 = (FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3;
            liveStateManagerV2LLLIILIL.LJIIIIZZ(C786380UmH.LIZ(feedCocreatorsNewStyleThreePresenter2.LJJIJLIJ(), feedCocreatorsNewStyleThreePresenter2.h), ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ());
            Aweme awemeLJJIJLIJ5 = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null) {
                authorUid = awemeLJJIJLIJ5.getAuthorUid();
            } else {
                authorUid = null;
            }
            Aweme awemeLJJIJLIJ6 = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null && (author2 = awemeLJJIJLIJ6.getAuthor()) != null) {
                lValueOf3 = Long.valueOf(author2.roomId);
            }
            if (authorUid != null && lValueOf3 != null) {
                C786510UmU c786510UmU = new C786510UmU();
                if (authorUid.length() > 0) {
                    c786510UmU.LIZIZ = Long.parseLong(authorUid);
                    c786510UmU.LIZ = lValueOf3.longValue();
                    EventBusWrapper.post(c786510UmU);
                }
            }
        }
        AsyncQuery asyncQueryLJJJJLL = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3).LJJJJLL();
        if (asyncQueryLJJJJLL != null) {
            asyncQueryLJJJJLL.LJJ(new ALambdaS529S0200000_4((FeedCocreatorsNewStyleThreePresenter) aLambdaS97S0400000_19.l3, (Aweme) aLambdaS97S0400000_19.l0, 32));
        }
        Function0 function0 = (Function0) aLambdaS97S0400000_19.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS97S0400000_19 aLambdaS97S0400000_19, Object obj) {
        boolean z;
        Object obj2;
        Object obj3;
        Pair pair = (Pair) obj;
        int size = ((List) aLambdaS97S0400000_19.l2).size();
        for (int i = 0; i < size; i++) {
            List list = (List) aLambdaS97S0400000_19.l2;
            if (i >= 0 && i < list.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                obj2 = list.get(i);
            } else {
                obj2 = 0L;
            }
            long jLongValue = ((Number) obj2).longValue();
            List list2 = (List) aLambdaS97S0400000_19.l1;
            if (i >= 0 && i < list2.size()) {
                obj3 = list2.get(i);
            } else {
                obj3 = 0;
            }
            int iIntValue = ((Number) obj3).intValue();
            Map map = (Map) pair.getFirst();
            Integer numValueOf = Integer.valueOf(iIntValue);
            Object map2 = map.get(numValueOf);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(numValueOf, map2);
            }
            Object obj4 = ((Map) map2).get(Long.valueOf(jLongValue));
            Object obj5 = obj4;
            if (obj4 == null) {
                UserLiveStatus userLiveStatus = new UserLiveStatus();
                userLiveStatus.LJFF(jLongValue);
                userLiveStatus.setRoomId(0L);
                userLiveStatus.setLiveStatus(0);
                obj5 = userLiveStatus;
            }
            UserLiveStatus userLiveStatus2 = (UserLiveStatus) obj5;
            Map<Integer, Map<Long, UserLiveStatus>> map3 = ((LiveStateManagerV2) aLambdaS97S0400000_19.l3).LIZLLL;
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            HashMap map4 = (HashMap) map3;
            Object map5 = map4.get(numValueOf2);
            if (map5 == null) {
                map5 = new HashMap();
                map4.put(numValueOf2, map5);
            }
            Object obj6 = ((Map) map5).get(Long.valueOf(jLongValue));
            Object obj7 = obj6;
            if (obj6 == null) {
                UserLiveStatus userLiveStatus3 = new UserLiveStatus();
                userLiveStatus3.LJFF(jLongValue);
                userLiveStatus3.setRoomId(0L);
                userLiveStatus3.setLiveStatus(0);
                obj7 = userLiveStatus3;
            }
            UserLiveStatus userLiveStatus4 = (UserLiveStatus) obj7;
            if (userLiveStatus4.LIZJ() != userLiveStatus2.LIZJ()) {
                ((LiveStateManagerV2) aLambdaS97S0400000_19.l3).LIZIZ.incrementAndGet();
                if (userLiveStatus4.LIZJ() != 0 && userLiveStatus2.LIZJ() == 0) {
                    ((LiveStateManagerV2) aLambdaS97S0400000_19.l3).LIZJ.incrementAndGet();
                }
            }
            Map<Integer, Map<Long, UserLiveStatus>> map6 = ((LiveStateManagerV2) aLambdaS97S0400000_19.l3).LIZLLL;
            Integer numValueOf3 = Integer.valueOf(iIntValue);
            HashMap map7 = (HashMap) map6;
            Object map8 = map7.get(numValueOf3);
            if (map8 == null) {
                map8 = new HashMap();
                map7.put(numValueOf3, map8);
            }
            ((Map) map8).put(Long.valueOf(jLongValue), userLiveStatus2);
            Map<Integer, Map<Long, Long>> map9 = ((LiveStateManagerV2) aLambdaS97S0400000_19.l3).LJ;
            Integer numValueOf4 = Integer.valueOf(iIntValue);
            HashMap map10 = (HashMap) map9;
            Object map11 = map10.get(numValueOf4);
            if (map11 == null) {
                map11 = new HashMap();
                map10.put(numValueOf4, map11);
            }
            ((Map) map11).put(Long.valueOf(jLongValue), Long.valueOf(System.currentTimeMillis()));
        }
        Function1<Map<Integer, ? extends Map<Long, UserLiveStatus>>, Unit> function1 = ((LiveStateRequest) aLambdaS97S0400000_19.l0).LJIIJJI;
        if (function1 != 0) {
            function1.invoke(pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS97S0400000_19 aLambdaS97S0400000_19, Object obj) {
        int size;
        int size2;
        int size3;
        int size4;
        String str;
        String str2;
        String str3;
        String str4;
        InterfaceC821540W4n spService;
        if (((Boolean) obj).booleanValue() && ((Ref.ObjectRef) aLambdaS97S0400000_19.l1).element != 0) {
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (spService = iIMService.getSpService()) != null) {
                spService.LIZ(GsonUtil.toJson(((Ref.ObjectRef) aLambdaS97S0400000_19.l1).element));
            }
            if (((ViewOnClickListenerC820510W0o) aLambdaS97S0400000_19.l3).d != null) {
                T t2 = ((Ref.ObjectRef) aLambdaS97S0400000_19.l1).element;
                Intrinsics.checkNotNull(t2);
                PrivacySettingViewModel.il1((ChatBlockSetting) t2);
            }
            ViewOnClickListenerC820510W0o viewOnClickListenerC820510W0o = (ViewOnClickListenerC820510W0o) aLambdaS97S0400000_19.l3;
            List list = (List) ((Ref.ObjectRef) aLambdaS97S0400000_19.l2).element;
            List list2 = (List) aLambdaS97S0400000_19.l0;
            viewOnClickListenerC820510W0o.getClass();
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (list2 != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            ArrayList arrayList = new ArrayList(Math.max(size, size2));
            if (list != null) {
                size3 = list.size();
            } else {
                size3 = 0;
            }
            if (list2 != null) {
                size4 = list2.size();
            } else {
                size4 = 0;
            }
            ArrayList arrayList2 = new ArrayList(Math.max(size3, size4));
            if (list2 != null) {
                for (Object obj2 : list2) {
                    if (list != null && !list.contains(obj2) && obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (list != null) {
                for (Object obj3 : list) {
                    if (list2 != null && !list2.contains(obj3) && obj3 != null) {
                        arrayList2.add(obj3);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Pair[] pairArr = new Pair[4];
                PrivacySettingViewModel privacySettingViewModel = viewOnClickListenerC820510W0o.d;
                if (privacySettingViewModel != null) {
                    str3 = privacySettingViewModel.d;
                } else {
                    str3 = null;
                }
                pairArr[0] = TuplesKt.to("enter_from", str3);
                PrivacySettingViewModel privacySettingViewModel2 = viewOnClickListenerC820510W0o.d;
                if (privacySettingViewModel2 != null) {
                    str4 = privacySettingViewModel2.h;
                } else {
                    str4 = null;
                }
                pairArr[1] = TuplesKt.to("previous_page", str4);
                pairArr[2] = TuplesKt.to("set_type", "add");
                pairArr[3] = TuplesKt.to("block_word", next);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("add_message_block_word", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.ui.ChatBlockCustomWordsFragment", "com.ss.android.ugc.aweme.setting.ui.ChatBlockCustomWordsFragment", "mobCustomBlockDiff", "(Ljava/util/List;Ljava/util/List;)V", "0");
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Pair[] pairArr2 = new Pair[4];
                PrivacySettingViewModel privacySettingViewModel3 = viewOnClickListenerC820510W0o.d;
                if (privacySettingViewModel3 != null) {
                    str = privacySettingViewModel3.d;
                } else {
                    str = null;
                }
                pairArr2[0] = TuplesKt.to("enter_from", str);
                PrivacySettingViewModel privacySettingViewModel4 = viewOnClickListenerC820510W0o.d;
                if (privacySettingViewModel4 != null) {
                    str2 = privacySettingViewModel4.h;
                } else {
                    str2 = null;
                }
                pairArr2[1] = TuplesKt.to("previous_page", str2);
                pairArr2[2] = TuplesKt.to("set_type", "delete");
                pairArr2[3] = TuplesKt.to("block_word", next2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("add_message_block_word", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.setting.ui.ChatBlockCustomWordsFragment", "com.ss.android.ugc.aweme.setting.ui.ChatBlockCustomWordsFragment", "mobCustomBlockDiff", "(Ljava/util/List;Ljava/util/List;)V", "0");
            }
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                String string = validTopActivity.getString(R.string.__res_0x7f117efe);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxToastV2.LJFF(validTopActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        } else {
            Activity validTopActivity2 = ActivityStack.getValidTopActivity();
            if (validTopActivity2 != null) {
                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                String string2 = validTopActivity2.getString(R.string.__res_0x7f117d7e);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxToastV22.LJFF(validTopActivity2, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0400000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<ChatBlockSetting> objectRef2, ViewOnClickListenerC820510W0o viewOnClickListenerC820510W0o, Ref.ObjectRef<List<String>> objectRef3, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l2 = viewOnClickListenerC820510W0o;
        this.l0 = objectRef3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0400000_19(List list, List<Long> list2, List<Integer> list3, LiveStateManagerV2 liveStateManagerV2, LiveStateRequest liveStateRequest) {
        super(1);
        this.$t = liveStateRequest;
        this.l2 = list;
        this.l1 = list2;
        this.l3 = list3;
        this.l0 = liveStateManagerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0400000_19(FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter, FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter2, List<CoCreatorStruct> list, Function0<Unit> function0, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l3 = feedCocreatorsNewStyleThreePresenter;
        this.l1 = feedCocreatorsNewStyleThreePresenter2;
        this.l2 = list;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0400000_19(Function0 function0, Function0<Boolean> function02, Function0<String> function03, Function1<? super Map<String, Object>, Unit> function1, Function1<? super String, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function0;
        this.l2 = function02;
        this.l3 = function03;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0400000_19(Map map, Map<PushSettingHelper.ReceiveType, ? extends LinearLayout> map2, C0W6I c0w6i, C0W5K c0w5k, LinearLayout linearLayout) {
        super(1);
        this.$t = linearLayout;
        this.l0 = map;
        this.l1 = map2;
        this.l2 = c0w6i;
        this.l3 = c0w5k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0400000_19(IntegratedLoginViewModel integratedLoginViewModel, IntegratedLoginViewModel integratedLoginViewModel2, BaseAccountLoginFragment baseAccountLoginFragment, IntegratedUser integratedUser, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = integratedLoginViewModel;
        this.l0 = integratedLoginViewModel2;
        this.l1 = baseAccountLoginFragment;
        this.l2 = integratedUser;
    }
}
