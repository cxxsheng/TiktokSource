package com.ss.android.ugc.aweme.search.common.aliencard;

import X.C1122550fD0;
import X.C14BG;
import X.C14BI;
import X.C14BJ;
import X.C21629519e6;
import X.C439101gY;
import X.C855003Fp;
import X.C877403Of;
import X.InterfaceC1194430h4w;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.hunter.HunterCardViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.search.common.aliencard.mob.PitayaInsertResultMobEvent;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ECSearchAlienCardComponent extends AbsFeedComponent {
    public final Lazy j;
    public int k;
    public List<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public C14BG f12041m;
    public Disposable n;
    public final C1122550fD0 o;
    public final C877403Of p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECSearchAlienCardComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        PitayaHelper.LIZIZ("aweme_ecom_search_general_inner");
        Disposable disposable = this.n;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventCenter.unregisterJsEventSubscriber("ecom.sku.add.cart", this.o);
        EventCenter.unregisterJsEventSubscriber("ecom.alencard.notinterested", this.p);
        C14BJ.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PitayaHelper.LIZ("aweme_ecom_search_general_inner", new InterfaceC1194430h4w() { // from class: X.14BH
            @Override // X.InterfaceC1194430h4w
            public final void onFailed() {
            }

            @Override // X.InterfaceC1194430h4w
            public final void onSuccess(JSONObject jSONObject) {
                if (jSONObject != null) {
                    jSONObject.optString("msg");
                    MutableLiveData<JSONObject> mutableLiveData = C14BJ.LIZ;
                    if (mutableLiveData != null) {
                        mutableLiveData.postValue(jSONObject);
                    }
                }
            }

            @Override // X.InterfaceC1194430h4w
            public final void LIZ(JSONObject jSONObject) {
                if (jSONObject != null) {
                    jSONObject.optInt("code", -1);
                    String strOptString = jSONObject.optString("msg", "");
                    String strOptString2 = jSONObject.optString("pitaya_trace_id", "");
                    PitayaInsertResultMobEvent pitayaInsertResultMobEvent = new PitayaInsertResultMobEvent();
                    pitayaInsertResultMobEvent.LJJI("insert_status", "failed");
                    pitayaInsertResultMobEvent.LJJI("error_code", "101");
                    pitayaInsertResultMobEvent.LJJI("error_msg", strOptString);
                    pitayaInsertResultMobEvent.LJJI("pitaya_trace_id", strOptString2);
                    pitayaInsertResultMobEvent.post();
                }
            }
        }, "detail");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0fD0] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.03Of] */
    public ECSearchAlienCardComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 248));
        this.k = -1;
        this.o = new JsEventSubscriber() { // from class: X.0fD0
            /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[PHI: r1
              0x003d: PHI (r1v6 java.lang.Object) = (r1v2 java.lang.Object), (r1v7 java.lang.Object) binds: [B:18:0x003b, B:16:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "jsEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.bytedance.ies.xbridge.XReadableMap r0 = r5.getParams()
                    if (r0 == 0) goto L2b
                    java.util.Map r3 = r0.toMap()
                Lf:
                    r2 = -1
                    if (r3 == 0) goto L1a
                    java.lang.String r0 = "scene_type"
                    java.lang.Object r1 = r3.get(r0)
                    if (r1 != 0) goto L1e
                L1a:
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                L1e:
                    r0 = 801(0x321, float:1.122E-42)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L2d
                    return
                L2b:
                    r3 = 0
                    goto Lf
                L2d:
                    if (r3 == 0) goto L37
                    java.lang.String r0 = "status_code"
                    java.lang.Object r1 = r3.get(r0)
                    if (r1 != 0) goto L3d
                L37:
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                    if (r3 == 0) goto L42
                L3d:
                    java.lang.String r0 = "status_msg"
                    r3.get(r0)
                L42:
                    r0 = 0
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L5d
                    com.ss.android.ugc.aweme.search.common.aliencard.ECSearchAlienCardComponent r0 = r4.a
                    android.content.Context r1 = r0.getContext()
                    java.lang.String r0 = "添加商品成功"
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r1, r0)
                    r0.show()
                    return
                L5d:
                    com.ss.android.ugc.aweme.search.common.aliencard.ECSearchAlienCardComponent r0 = r4.a
                    android.content.Context r1 = r0.getContext()
                    java.lang.String r0 = "添加商品失败"
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r1, r0)
                    r0.show()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1122550fD0.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
        this.p = new JsEventSubscriber() { // from class: X.03Of
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                try {
                    Result.m1866constructorimpl(Boolean.valueOf(feedContext.feedViewPagerContext().moveViewPagerToNext(true)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ali9.ECSearchAlienCardComponent$notInterestedJsEventSubscriber$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) throws JSONException {
        String aid;
        String strOptString;
        FeedEventCardClientData feedEventCardClientData;
        String str;
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected position = ");
        sb.append(i);
        sb.append(" currentIndex = ");
        sb.append(LJJLIL());
        sb.append(" aid = ");
        Aweme currentAweme = getCurrentAweme();
        List<Aweme> awemeList = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("ECSearchAlienCard", StringBuilderCache.release(sb));
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            FeedEventCardInfo feedEventCardInfo = currentAweme2.feedEventCardInfo;
            if (feedEventCardInfo != null && (str = feedEventCardInfo.feData) != null) {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("cache_key");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rank", i);
                jSONObject2.put("aweme_id", currentAweme2.getAid());
                jSONObject2.put("enter_from", "general_search");
                jSONObject2.put("sub_enter_from", "general_search_inner");
                jSONObject.put("logExtraDict", jSONObject2);
                FeedEventCardInfo feedEventCardInfo2 = currentAweme2.feedEventCardInfo;
                if (feedEventCardInfo2 != null) {
                    feedEventCardInfo2.feData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            } else {
                strOptString = "";
            }
            FeedEventCardInfo feedEventCardInfo3 = currentAweme2.feedEventCardInfo;
            if (feedEventCardInfo3 != null && (feedEventCardClientData = feedEventCardInfo3.clientData) != null) {
                awemeList = feedEventCardClientData.getAwemeList();
            }
            if (strOptString.length() > 0 && awemeList != null && !awemeList.isEmpty()) {
                HunterDataManager.INSTANCE.relateAwemesForKey(awemeList, strOptString);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<C439101gY> mutableLiveData;
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null && !arguments.getBoolean("isInnerReRank", false)) {
            return;
        }
        EventCenter.registerJsEventSubscriber("ecom.sku.add.cart", this.o);
        EventCenter.registerJsEventSubscriber("ecom.alencard.notinterested", this.p);
        MutableLiveData<JSONObject> mutableLiveData2 = new MutableLiveData<>();
        C14BJ.LIZ = mutableLiveData2;
        mutableLiveData2.observe(fragment, new C855003Fp(new ALambdaS924S0100000_40(this, 212)));
        C14BI c14bi = (C14BI) this.j.getValue();
        if (c14bi != null && (mutableLiveData = c14bi.a) != null) {
            mutableLiveData.observe(fragment, new C855003Fp(new ALambdaS924S0100000_40(this, 213)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) throws JSONException {
        BulletVideoViewHolder bulletVideoViewHolder;
        BulletHolderContainerView bulletHolderContainerView;
        Context contextP;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C21629519e6.LJJIJLIJ(currentAweme) && LJJLIL() == i) {
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if ((currentViewHolderP instanceof HunterCardViewHolder) && (bulletVideoViewHolder = (BulletVideoViewHolder) currentViewHolderP) != null && (bulletHolderContainerView = bulletVideoViewHolder.r4) != null && (contextP = this.a.getContextP()) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("positionOffsetPixels", UIUtils.px2dip(contextP, i2));
                bulletHolderContainerView.LJIILIIL(bulletHolderContainerView.LJIILJJIL("cellScrolled", jSONObject));
            }
        }
    }

    public static void LJJZ(ECSearchAlienCardComponent eCSearchAlienCardComponent, C439101gY c439101gY, String str, String str2, String str3, int i) {
        String strLJI;
        String strLJ;
        String strLIZ;
        String strLIZIZ;
        String strLJII;
        String strLJIIIIZZ;
        LogPbBean logPbBeanLIZIZ;
        String imprId = null;
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        PitayaInsertResultMobEvent pitayaInsertResultMobEvent = new PitayaInsertResultMobEvent();
        pitayaInsertResultMobEvent.LJJI("insert_status", str);
        pitayaInsertResultMobEvent.LJJI("error_code", str2);
        pitayaInsertResultMobEvent.LJJI("aweme_id", str3);
        pitayaInsertResultMobEvent.LJJIJIIJI("general_search");
        pitayaInsertResultMobEvent.LJJI("sub_enter_from", "general_search_inner");
        C14BG c14bg = eCSearchAlienCardComponent.f12041m;
        if (c14bg != null) {
            strLJI = c14bg.LJI();
        } else {
            strLJI = null;
        }
        pitayaInsertResultMobEvent.LJJZ(strLJI);
        C14BG c14bg2 = eCSearchAlienCardComponent.f12041m;
        if (c14bg2 != null) {
            strLJ = c14bg2.LJ();
        } else {
            strLJ = null;
        }
        pitayaInsertResultMobEvent.LJJI("pitaya_trace_id", strLJ);
        C14BG c14bg3 = eCSearchAlienCardComponent.f12041m;
        if (c14bg3 != null) {
            strLIZ = c14bg3.LIZ();
        } else {
            strLIZ = null;
        }
        pitayaInsertResultMobEvent.LJJI("general_inner_enter_inner_doc_id", strLIZ);
        C14BG c14bg4 = eCSearchAlienCardComponent.f12041m;
        if (c14bg4 != null) {
            strLIZIZ = c14bg4.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pitayaInsertResultMobEvent.LJJI("general_inner_enter_inner_search_id", strLIZIZ);
        C14BG c14bg5 = eCSearchAlienCardComponent.f12041m;
        if (c14bg5 != null) {
            strLJII = c14bg5.LJII();
        } else {
            strLJII = null;
        }
        pitayaInsertResultMobEvent.LJJI("general_inner_trigger_doc_id", strLJII);
        C14BG c14bg6 = eCSearchAlienCardComponent.f12041m;
        if (c14bg6 != null) {
            strLJIIIIZZ = c14bg6.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        pitayaInsertResultMobEvent.LJJI("general_inner_trigger_search_id", strLJIIIIZZ);
        if (c439101gY != null && (logPbBeanLIZIZ = c439101gY.LIZIZ()) != null) {
            imprId = logPbBeanLIZIZ.getImprId();
        }
        pitayaInsertResultMobEvent.LJJLIIIJ(imprId);
        pitayaInsertResultMobEvent.post();
    }
}
