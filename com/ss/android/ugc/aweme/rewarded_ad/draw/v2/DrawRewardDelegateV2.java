package com.ss.android.ugc.aweme.rewarded_ad.draw.v2;

import X.C1233060i5F;
import X.C1355290lGO;
import X.C1355480lGh;
import X.C1405220mYv;
import X.C1405230mYw;
import X.C19OA;
import X.C19OB;
import X.C19OC;
import X.C19OF;
import X.C19OI;
import X.C19OK;
import X.C19OM;
import X.C19OQ;
import X.C19OR;
import X.C20341214bn;
import X.C21542119Ce;
import X.C21562019Jv;
import X.C413501cQ;
import X.C787810Uoa;
import X.InterfaceC787820Uob;
import X.InterfaceC811520Vlj;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.feed.model.AdGroupType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v2.DrawRewardDelegateV2;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v2.network.DrawRewardDetailApi;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v2.ui.DrawPendantV2RootUIModule;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimerNG;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DrawRewardDelegateV2 implements C19OA, InterfaceC811520Vlj, InterfaceC787820Uob {
    public static final Lazy<Keva> w = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(852));
    public final C19OF a;
    public final C19OM b;
    public final DrawTrackModel c;
    public C1355290lGO d;
    public C1355480lGh e;
    public C1405230mYw f;
    public int g;
    public int h;
    public final C19OR i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f11966m;
    public Aweme n;
    public final String o;
    public final RewardedAdTimerNG p;
    public final Map<Aweme, C19OI> q;
    public final C19OC r;
    public final QUIManager s;

    /* renamed from: t, reason: collision with root package name */
    public final float f11967t;
    public final float u;
    public final C19OB v;

    @Override // X.InterfaceC811520Vlj
    public final void LIZ(boolean z) {
    }

    @Override // X.C19OA
    public final void LJI() {
    }

    @Override // X.C19OA
    public final DrawTrackModel LJFF() {
        return this.c;
    }

    public final Context LJIILIIL() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.C19OA
    public final void LJIIJ() {
        RewardedAdTimerNG rewardedAdTimerNG = this.p;
        if (this.l) {
            return;
        }
        rewardedAdTimerNG.LIZLLL(false);
    }

    @Override // X.C19OA
    public final void LIZLLL() {
        RewardedAdTimerNG rewardedAdTimerNG = this.p;
        C19OI c19oiLJIILJJIL = LJIILJJIL();
        if (c19oiLJIILJJIL != null && c19oiLJIILJJIL.LIZJ && !this.l) {
            return;
        }
        rewardedAdTimerNG.LIZJ();
    }

    public final void LJIILLIIL() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.b.LIZIZ(new C21542119Ce(this.j, this.g, 4));
    }

    @Override // X.C19OA
    public final C19OQ LIZIZ() {
        String string = LJIILIIL().getString(R.string.__res_0x7f112698);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = this.a.LIZJ;
        String string2 = LJIILIIL().getString(R.string.__res_0x7f112693);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new C19OQ(string, i, string2);
    }

    @Override // X.C19OA
    public final void LIZJ() throws JSONException {
        C21562019Jv.LIZIZ(this);
        C787810Uoa.LJII(this);
        RewardedAdTimerNG rewardedAdTimerNG = this.p;
        synchronized (rewardedAdTimerNG) {
            rewardedAdTimerNG.LIZLLL(true);
            ((ArrayList) rewardedAdTimerNG.LJ).clear();
        }
        LJIILLIIL();
        EventCenter.unregisterJsEventSubscriber("on_draw_reward", this.v);
        this.s.unbind(DrawPendantV2RootUIModule.class);
    }

    public final C19OI LJIILJJIL() {
        Aweme aweme = this.n;
        if (aweme != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.q;
            Object c19oi = linkedHashMap.get(aweme);
            if (c19oi == null) {
                c19oi = new C19OI(C20341214bn.LIZIZ(C20341214bn.LIZ(aweme)), this.r);
                linkedHashMap.put(aweme, c19oi);
            }
            return (C19OI) c19oi;
        }
        return null;
    }

    @Override // X.InterfaceC811520Vlj
    public final void onComplete() {
        String ecpm;
        this.j = true;
        C1355480lGh c1355480lGh = this.e;
        String str = null;
        if (c1355480lGh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundViewModel");
            c1355480lGh = null;
        }
        c1355480lGh.a.postValue(Float.valueOf(1.0f));
        if (this.k) {
            return;
        }
        DrawRewardDetailApi.ReadApi readApi = DrawRewardDetailApi.LIZ;
        int i = this.h;
        List listTakeLast = CollectionsKt___CollectionsKt.takeLast(this.a.LJ.invoke(), 4);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTakeLast, 10));
        Iterator it = listTakeLast.iterator();
        while (it.hasNext()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) it.next());
            if (awemeRawAdLIZIZ != null) {
                ecpm = awemeRawAdLIZIZ.getEcpm();
            } else {
                ecpm = null;
            }
            arrayList.add(ecpm);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (StringExtKt.isNotNullOrEmpty((String) next)) {
                arrayList2.add(next);
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() > 0) {
            str = strJoinToString$default;
        }
        DrawRewardDetailApi.LIZ.getDrawDetail(i, str, 3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 174), 67), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 175), 67));
    }

    @Override // X.C19OA
    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILL(activity).setVisibility(0);
    }

    @Override // X.C19OA
    public final void LJIIJJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILL(activity).setVisibility(8);
    }

    @Override // X.C19OA
    public final void LJIIL(String str) {
        String aid;
        C19OI c19oiLJIILJJIL;
        Aweme aweme = this.n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str) && (c19oiLJIILJJIL = LJIILJJIL()) != null) {
            c19oiLJIILJJIL.LIZJ = true;
            c19oiLJIILJJIL.LIZIZ.run();
        }
    }

    public final View LJIILL(Activity activity) {
        View view;
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
        Intrinsics.checkNotNull(viewGroup);
        Object tag = viewGroup.getTag(R.id._33s_res_0x7f0ac30d);
        if ((tag instanceof View) && (view = (View) tag) != null) {
            return view;
        }
        this.s.init((QUIModule) new DrawPendantV2RootUIModule(), (Context) activity, true);
        this.s.bind(DrawPendantV2RootUIModule.class, new C19OK(this.a.LIZJ, this.i, new ALambdaS875S0100000_44(this, 519)));
        View viewRootView = this.s.rootView();
        viewRootView.setX(this.f11967t);
        viewRootView.setY(this.u);
        viewGroup.addView(this.s.rootView(), -2, -2);
        View viewRootView2 = this.s.rootView();
        viewGroup.setTag(R.id._33s_res_0x7f0ac30d, viewRootView2);
        return viewRootView2;
    }

    @Override // X.C19OA
    public final void LJ(Aweme aweme) throws JSONException {
        Long creativeId;
        boolean z;
        Long creativeId2;
        JSONObject jSONObjectLIZJ;
        Long creativeId3;
        JSONObject logExtraJSONObject;
        this.n = aweme;
        if (aweme != null) {
            C19OR c19or = this.i;
            JSONObject jSONObject = new JSONObject();
            Map<Long, DrawTaskData> map = this.a.LIZLLL;
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            String strOptString = null;
            if (awemeRawAdLIZIZ != null) {
                creativeId = awemeRawAdLIZIZ.getCreativeId();
            } else {
                creativeId = null;
            }
            if (map.get(creativeId) != null) {
                z = true;
            } else {
                z = false;
            }
            ExtensionsKt.LJ(jSONObject, "can_show", Boolean.valueOf(z));
            Map<Long, DrawTaskData> map2 = this.a.LIZLLL;
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeId2 = awemeRawAdLIZIZ2.getCreativeId();
            } else {
                creativeId2 = null;
            }
            DrawTaskData drawTaskData = map2.get(creativeId2);
            if (drawTaskData != null) {
                jSONObjectLIZJ = GsonUtilKt.LIZJ(drawTaskData);
            } else {
                jSONObjectLIZJ = null;
            }
            ExtensionsKt.LJ(jSONObject, "reward_data", jSONObjectLIZJ);
            ExtensionsKt.LJ(jSONObject, "id", aweme.getAid());
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                creativeId3 = awemeRawAdLIZIZ3.getCreativeId();
            } else {
                creativeId3 = null;
            }
            ExtensionsKt.LJ(jSONObject, "creative_id", creativeId3);
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null && (logExtraJSONObject = awemeRawAdLIZIZ4.getLogExtraJSONObject()) != null) {
                strOptString = logExtraJSONObject.optString("req_id");
            }
            ExtensionsKt.LJ(jSONObject, "request_id", strOptString);
            c19or.onEvent(new C413501cQ("on_draw_selected", jSONObject));
        }
    }

    @Override // X.C19OA
    public final void LJIIIIZZ(FragmentActivity activity) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C21562019Jv.LIZ(this, activity);
        this.d = (C1355290lGO) ViewModelProviders.of(activity).get(C1355290lGO.class);
        this.e = C1233060i5F.LIZ(activity);
        this.f = C1405220mYv.LIZ(activity);
        boolean z = false;
        LJIILL(activity).setVisibility(0);
        this.p.LIZIZ(this);
        C787810Uoa.LJFF(this, ArraysKt___ArraysKt.toList(ConvertPageType.values()));
        Lazy<Keva> lazy = w;
        int i = lazy.getValue().getInt("key_watch_count", 0);
        lazy.getValue().storeInt("key_watch_count", i + 1);
        if (i <= 3) {
            z = true;
        }
        C1355480lGh c1355480lGh = null;
        if (z) {
            C1355290lGO c1355290lGO = this.d;
            if (c1355290lGO == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendViewModel");
                c1355290lGO = null;
            }
            String string = LJIILIIL().getResources().getString(R.string.__res_0x7f112697);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1355290lGO.Yk1(string, String.valueOf(this.g));
        }
        C1355480lGh c1355480lGh2 = this.e;
        if (c1355480lGh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundViewModel");
        } else {
            c1355480lGh = c1355480lGh2;
        }
        c1355480lGh.b.postValue(String.valueOf(this.g));
        EventCenter.registerJsEventSubscriber("on_draw_reward", this.v);
    }

    @Override // X.InterfaceC787820Uob
    public final void S1(int i, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.f11966m == null) {
            this.f11966m = Integer.valueOf(i);
        }
    }

    @Override // X.InterfaceC787820Uob
    public final void Gg(int i, long j, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Integer num = this.f11966m;
        if (num != null && num.intValue() == i) {
            this.f11966m = null;
            this.p.LJ(j, RewardedAdTimerNG.UpdateType.BONUS);
        }
    }

    @Override // X.InterfaceC811520Vlj
    public final void LJIIIZ(long j, float f, RewardedAdTimerNG.UpdateType type) {
        C19OI c19oiLJIILJJIL;
        Intrinsics.checkNotNullParameter(type, "type");
        C19OI c19oiLJIILJJIL2 = LJIILJJIL();
        if (c19oiLJIILJJIL2 != null) {
            if (type == RewardedAdTimerNG.UpdateType.DEFAULT && (c19oiLJIILJJIL = LJIILJJIL()) != null) {
                long j2 = c19oiLJIILJJIL.LIZLLL + j;
                c19oiLJIILJJIL.LIZLLL = j2;
                if (!c19oiLJIILJJIL.LIZJ && j2 >= c19oiLJIILJJIL.LIZ) {
                    c19oiLJIILJJIL.LIZJ = true;
                    c19oiLJIILJJIL.LIZIZ.run();
                }
            }
            if (c19oiLJIILJJIL2.LIZJ) {
                LJIIJ();
            }
        }
        C1355480lGh c1355480lGh = this.e;
        if (c1355480lGh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundViewModel");
            c1355480lGh = null;
        }
        c1355480lGh.a.postValue(Float.valueOf(f));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.19OC] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.19OB] */
    public DrawRewardDelegateV2(List awemeList, C19OF c19of, C19OM rewardCallback) {
        String aid;
        DrawTrackModel drawTrackModel = c19of.LJI;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(rewardCallback, "rewardCallback");
        this.a = c19of;
        this.b = rewardCallback;
        this.c = drawTrackModel;
        this.g = c19of.LIZ;
        this.h = 1;
        this.i = new C19OR();
        this.n = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0);
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.o = aid;
        this.p = new RewardedAdTimerNG(C20341214bn.LIZIZ(c19of.LIZIZ));
        this.q = new LinkedHashMap();
        this.r = new Runnable() { // from class: X.19OC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                Long creativeId;
                Aweme aweme2;
                String string;
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                DrawRewardDelegateV2 drawRewardDelegateV2 = this.a;
                Map<Long, DrawTaskData> map = drawRewardDelegateV2.a.LIZLLL;
                Aweme aweme3 = drawRewardDelegateV2.n;
                C1355290lGO c1355290lGO = null;
                if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                    creativeId = awemeRawAdLIZIZ2.getCreativeId();
                } else {
                    creativeId = null;
                }
                DrawTaskData drawTaskData = map.get(creativeId);
                boolean z = false;
                if (drawTaskData != null && drawTaskData.isStayTimeTask() && !drawTaskData.isCompleted()) {
                    Aweme aweme4 = drawRewardDelegateV2.n;
                    if ((aweme4 != null && aweme4.isLive()) || ((aweme2 = drawRewardDelegateV2.n) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getGroupType() == AdGroupType.VIDEO_LIVE.getType())) {
                        string = drawRewardDelegateV2.LJIILIIL().getResources().getString(R.string.__res_0x7f112699);
                    } else {
                        string = drawRewardDelegateV2.LJIILIIL().getResources().getString(R.string.__res_0x7f11269a);
                    }
                    Intrinsics.checkNotNull(string);
                    String string2 = drawRewardDelegateV2.LJIILIIL().getResources().getString(R.string.__res_0x7f11269b);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    C1355290lGO c1355290lGO2 = drawRewardDelegateV2.d;
                    if (c1355290lGO2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extendViewModel");
                    } else {
                        c1355290lGO = c1355290lGO2;
                    }
                    c1355290lGO.Yk1(string, string2);
                }
                if (this.a.a.LJFF.invoke().booleanValue()) {
                    return;
                }
                List<Aweme> listInvoke = this.a.a.LJ.invoke();
                DrawRewardDelegateV2 drawRewardDelegateV22 = this.a;
                if ((listInvoke instanceof Collection) && listInvoke.isEmpty()) {
                    z = true;
                } else {
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        C19OI c19oi = (C19OI) ((LinkedHashMap) drawRewardDelegateV22.q).get(it.next());
                        if (c19oi == null || !c19oi.LIZJ) {
                            break;
                        }
                    }
                    z = true;
                }
                this.a.l = z;
            }
        };
        this.s = new QUIManager();
        this.f11967t = UIUtils.dip2Px(LJIILIIL(), (UIUtils.px2dip(LJIILIIL(), UIUtils.getScreenWidth(LJIILIIL())) * 0.96f) - 139.0f);
        this.u = UIUtils.dip2Px(LJIILIIL(), 132.0f);
        this.v = new JsEventSubscriber() { // from class: X.19OB
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws Resources.NotFoundException {
                Long creativeId;
                int i;
                C1405230mYw c1405230mYw;
                MutableLiveData<Integer> mutableLiveData;
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                DrawRewardDelegateV2 drawRewardDelegateV2 = this.a;
                Map<Long, DrawTaskData> map = drawRewardDelegateV2.a.LIZLLL;
                Aweme aweme2 = drawRewardDelegateV2.n;
                String aid2 = null;
                if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    creativeId = awemeRawAdLIZIZ.getCreativeId();
                } else {
                    creativeId = null;
                }
                DrawTaskData drawTaskData = map.get(creativeId);
                if (drawTaskData != null) {
                    drawTaskData.setCompleted(true);
                }
                XReadableMap params = jsEvent.getParams();
                if (params != null && (i = params.getInt("amount")) > 0) {
                    DrawRewardDelegateV2 drawRewardDelegateV22 = this.a;
                    drawRewardDelegateV22.g += i;
                    C1355290lGO c1355290lGO = drawRewardDelegateV22.d;
                    if (c1355290lGO == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extendViewModel");
                        c1355290lGO = null;
                    }
                    String string = this.a.LJIILIIL().getResources().getString(R.string.__res_0x7f112697);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c1355290lGO.Yk1(string, String.valueOf(this.a.g));
                    C1355290lGO c1355290lGO2 = this.a.d;
                    if (c1355290lGO2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extendViewModel");
                        c1355290lGO2 = null;
                    }
                    MutableLiveData<String> mutableLiveData2 = c1355290lGO2.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('+');
                    sb.append(i);
                    mutableLiveData2.postValue(StringBuilderCache.release(sb));
                    C1355480lGh c1355480lGh = this.a.e;
                    if (c1355480lGh == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roundViewModel");
                        c1355480lGh = null;
                    }
                    c1355480lGh.b.postValue(String.valueOf(this.a.g));
                    C19AI.LIZIZ();
                    Aweme aweme3 = this.a.n;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    }
                    if (Intrinsics.areEqual(aid2, this.a.o) && (c1405230mYw = this.a.f) != null && (mutableLiveData = c1405230mYw.a) != null) {
                        mutableLiveData.postValue(0);
                    }
                }
            }
        };
    }
}
