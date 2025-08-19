package com.ss.android.ugc.aweme.commerce.sdk.feed.live;

import X.C586610Msq;
import X.C589380MxJ;
import X.C591660N2j;
import X.C591870N3e;
import X.C591890N3g;
import X.InterfaceC2257751DIk;
import X.InterfaceC590270Myk;
import X.InterfaceC938700aQT;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECCheckliveStatusManager implements InterfaceC590270Myk, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final String a;
    public final ECHybridListEngine b;
    public final Lifecycle c;
    public final Lazy d;
    public final CopyOnWriteArrayList<C591660N2j> e;
    public final LifecycleCoroutineScope f;
    public boolean g;
    public final Lazy h;
    public Function1<? super C591660N2j, Unit> i;
    public Function1<? super C591660N2j, Unit> j;
    public final C591890N3g k;
    public final C591870N3e l;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // X.InterfaceC590270Myk
    public final void LIZJ() {
        int iIntValue;
        int i;
        ArrayList arrayList;
        int i2;
        ECHybridListItemVO eCHybridListItemVO;
        Object itemData;
        LiveCardData liveCardData;
        String roomId;
        String uid;
        DataResolver dataResolver;
        ArrayList<ECHybridListItemVO> arrayList2;
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        ArrayList arrayList3 = new ArrayList();
        if (!Intrinsics.areEqual(((C586610Msq) this.h.getValue()).LIZIZ(), Boolean.TRUE) && (eCHybridListEngine = this.b) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            recyclerView.LJJJ(new ALambdaS898S0100000_14(arrayList3, (List<C591660N2j>) 508));
        }
        Integer numLIZ = ((C586610Msq) this.h.getValue()).LIZ();
        int size = 0;
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            ECHybridListEngine eCHybridListEngine2 = this.b;
            C591660N2j c591660N2j = (C591660N2j) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList3);
            if (c591660N2j != null) {
                i = c591660N2j.LIZJ;
            } else {
                i = 0;
            }
            if (eCHybridListEngine2 != null && (dataResolver = eCHybridListEngine2.LJFF) != null && (arrayList2 = dataResolver.k) != null) {
                arrayList = new ArrayList(arrayList2);
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                size = arrayList.size();
                i2 = 0;
            } else {
                i2 = 0;
            }
            for (int i3 = i + 1; i3 < size; i3++) {
                if (arrayList != null && (eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.getOrNull(arrayList, i3)) != null && (itemData = eCHybridListItemVO.getItemData()) != null) {
                    try {
                        if ((itemData instanceof LiveCardData) && (liveCardData = (LiveCardData) itemData) != null) {
                            LiveCardData.Live live = liveCardData.getLive();
                            String str = "0";
                            if (live == null || (roomId = live.getRoomId()) == null) {
                                roomId = "0";
                            }
                            LiveCardData.Live live2 = liveCardData.getLive();
                            if (live2 != null && (uid = live2.getUid()) != null) {
                                str = uid;
                            }
                            arrayList3.add(new C591660N2j(roomId, str, i3));
                            i2++;
                            if (i2 >= iIntValue) {
                                break;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.l.ECCheckliveStatusManager", "collectOffScreenLiveRooms", "java/lang/Exception", ProfileManager.VERSION);
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("JSON parsing error: ");
                        sb.append(e.getMessage());
                        ECMallLogUtil.LIZIZ(c589380MxJ, StringBuilderCache.release(sb));
                    }
                }
            }
        }
        if (!arrayList3.isEmpty()) {
            this.e.clear();
            this.e.addAll(arrayList3);
            BuildersKt__Builders_commonKt.launch$default(this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ECCheckliveStatusManager$postSubscribeRequest$1(this, "gul_feed_refresh", null), 2, null);
        }
    }

    @Override // X.InterfaceC590270Myk
    public final void LIZIZ(C591660N2j liveData) throws JSONException {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", liveData.LIZ);
        jSONObject.put("user_id", liveData.LIZIZ);
        jSONObject.put("outflow_order", liveData.LIZJ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("visible_live_card_status_change", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager", "com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager", "reportLiveStatusChanges", "(Lcom/bytedance/android/ec/hybrid/list/ability/CheckLiveData;)V", "0");
    }

    @Override // X.InterfaceC590270Myk
    public final void LIZLLL(C591660N2j liveData) throws JSONException {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", liveData.LIZ);
        jSONObject.put("user_id", liveData.LIZIZ);
        jSONObject.put("outflow_order", liveData.LIZJ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ecom_mall_remove_live", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager", "com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager", "reportMoveLive", "(Lcom/bytedance/android/ec/hybrid/list/ability/CheckLiveData;)V", "0");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((IHostCheckLive) this.d.getValue()).LLLLILI();
        ((IHostCheckLive) this.d.getValue()).LJJII(this.a);
        this.c.removeObserver(this);
    }

    @Override // X.InterfaceC590270Myk
    public final void LIZ(Function1<? super C591660N2j, Unit> dealWithLivingOff, Function1<? super C591660N2j, Unit> dealWithLivingOn) {
        Intrinsics.checkNotNullParameter(dealWithLivingOff, "dealWithLivingOff");
        Intrinsics.checkNotNullParameter(dealWithLivingOn, "dealWithLivingOn");
        this.j = dealWithLivingOn;
        this.i = dealWithLivingOff;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0N3g] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0N3e] */
    public ECCheckliveStatusManager(String sceneId, ECHybridListEngine eCHybridListEngine, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = sceneId;
        this.b = eCHybridListEngine;
        this.c = lifecycle;
        lifecycle.addObserver(this);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(713));
        this.e = new CopyOnWriteArrayList<>();
        this.f = LifecycleKt.getCoroutineScope(lifecycle);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.i = AFLambdaS368S0000000_14.get$arr$(243);
        this.j = AFLambdaS368S0000000_14.get$arr$(244);
        this.k = new InterfaceC2257751DIk() { // from class: X.0N3g
            @Override // X.InterfaceC2257751DIk
            public final void LIZ() {
            }

            @Override // X.InterfaceC2257751DIk
            public final void LIZIZ(boolean z) {
            }
        };
        this.l = new InterfaceC938700aQT() { // from class: X.0N3e
            @Override // X.InterfaceC938700aQT
            public final void LIZ(C0AG6 message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Iterator<C591660N2j> it = this.LIZ.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    final C591660N2j next = it.next();
                    if (Intrinsics.areEqual(StringsKt__StringNumberConversionsKt.toLongOrNull(next.LIZ), message.b)) {
                        if (message.c == null) {
                            message.c = 0;
                        }
                        Integer num = message.c;
                        if (num != null && num.intValue() == 0) {
                            final ECCheckliveStatusManager eCCheckliveStatusManager = this.LIZ;
                            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0N3d
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Function1<? super C591660N2j, Unit> function1 = eCCheckliveStatusManager.i;
                                    C591660N2j c591660N2j = next;
                                    Intrinsics.checkNotNull(c591660N2j);
                                    function1.invoke(c591660N2j);
                                }
                            });
                        } else {
                            final ECCheckliveStatusManager eCCheckliveStatusManager2 = this.LIZ;
                            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0N3f
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Function1<? super C591660N2j, Unit> function1 = eCCheckliveStatusManager2.j;
                                    C591660N2j c591660N2j = next;
                                    Intrinsics.checkNotNull(c591660N2j);
                                    function1.invoke(c591660N2j);
                                }
                            });
                        }
                    }
                }
            }
        };
    }
}
