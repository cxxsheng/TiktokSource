package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageHideParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2BtmComponentComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2BtmComponentComponentFactory LIZJ() {
        return new NearbyC2BtmComponentComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2BtmComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return C975920bOV.LIZ(nearbyC2Context.getPageType());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0br4
            public final C1B2O i;

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onCreate() {
                String str;
                C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.e);
                if (c993790brKLJIIL != null) {
                    str = c993790brKLJIIL.LJJJJJL;
                } else {
                    str = null;
                }
                int i = C0GA3.LIZ[this.e.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C1008860cFd.LJIILL(this.i, "a2552.b834745", str);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    C1008860cFd.LJIILL(this.i, "a2552.b735718", str);
                    return;
                }
                C1008860cFd.LJIILL(this.i, "a2552.b809975", str);
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageResume(boolean z) {
                this.f = true;
                C1008860cFd.LJIIL(this.i, Boolean.TRUE, 1);
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageStop(boolean z) {
                boolean z2 = false;
                this.f = false;
                C1B2O c1b2o = this.i;
                Boolean bool = Boolean.TRUE;
                Intrinsics.checkNotNullParameter(c1b2o, "<this>");
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageHideParams pageHideParams = new PageHideParams();
                if (bool != null) {
                    z2 = true;
                }
                pageHideParams.setReuse(z2);
                btmSDK.onPageHide((Fragment) c1b2o, (Boolean) null, pageHideParams);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePauseP(C1690660tzJ c1690660tzJ) {
                boolean z;
                C1B2O fragment;
                C988060bi5 c988060bi5LIZ;
                String str;
                String str2;
                String strReplace$default;
                JSONObject json;
                Object objOpt;
                String str3;
                List<BcmRawChain.Item> list;
                BcmRawChain.Item item;
                BcmRawChain.Item.Content content;
                BcmParams page;
                WeakReference<C993790brK> weakReference;
                C993790brK c993790brK;
                JSONObject jSONObject;
                super.handlePauseP(c1690660tzJ);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (!((Boolean) callScope.getCallResult().value).booleanValue() && c1690660tzJ != null) {
                    if (c1690660tzJ.LIZ == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z || (c1690660tzJ != null && c1690660tzJ.LIZ == 4)) {
                        NearbyPageType nearbyPageType = this.e;
                        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                        if (nearbyPageType == nearbyPageType2 && C993640br5.LIZJ() != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onExitHomepageFresh: 发送exit_homepage_life_opt埋点 ");
                            sb.append(System.currentTimeMillis());
                            C981310bXC.LIZ(StringBuilderCache.release(sb));
                            InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.e);
                            if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
                                boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.e);
                                if (nearbyEnterStatusHelperLIZ != null) {
                                    c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
                                } else {
                                    c988060bi5LIZ = null;
                                }
                                NearbyPageType nearbyPageType3 = this.e;
                                if (c988060bi5LIZ != null) {
                                    str = c988060bi5LIZ.LIZ;
                                } else {
                                    str = null;
                                }
                                FragmentActivity activity = fragment.getActivity();
                                if (c988060bi5LIZ != null) {
                                    str2 = c988060bi5LIZ.LIZIZ;
                                } else {
                                    str2 = null;
                                }
                                EventMapBuilder eventMapBuilderLIZLLL = C994330bsC.LIZLLL(nearbyPageType3, str, activity, str2, null, 16);
                                C994330bsC.LIZJ(eventMapBuilderLIZLLL);
                                C987290bgq.LIZJ(eventMapBuilderLIZLLL, this.e);
                                NearbyPageType pageType = this.e;
                                Intrinsics.checkNotNullParameter(eventMapBuilderLIZLLL, "<this>");
                                Intrinsics.checkNotNullParameter(pageType, "pageType");
                                if (pageType == nearbyPageType2 && (weakReference = C987290bgq.LIZ) != null && (c993790brK = weakReference.get()) != null && (jSONObject = c993790brK.LJJJI) != null) {
                                    eventMapBuilderLIZLLL.appendParam("notice_category", jSONObject.optString("notice_category"));
                                    eventMapBuilderLIZLLL.appendParam("bubble_type_category", jSONObject.optString("bubble_type_category"));
                                    eventMapBuilderLIZLLL.appendParam("scene_category", jSONObject.optString("scene_category"));
                                    eventMapBuilderLIZLLL.appendParam("scene_category_detail", jSONObject.optString("scene_category_detail"));
                                }
                                Map<String, String> mapBuilder = eventMapBuilderLIZLLL.builder();
                                Intrinsics.checkNotNull(mapBuilder);
                                C1008860cFd.LJIIJJI(fragment, "c0.d0", mapBuilder);
                                Context context = fragment.getContext();
                                if (context != null) {
                                    C993640br5.LIZJ.remove(context);
                                    try {
                                        BcmRawChain bcmRawChainLJII = C1008860cFd.LJII(1, 4, fragment);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("setBCMExit 获取原始的enterId == ");
                                        if (bcmRawChainLJII == null) {
                                            json = null;
                                        } else {
                                            json = bcmRawChainLJII.toJSON();
                                        }
                                        sb2.append(json);
                                        C981310bXC.LIZ(StringBuilderCache.release(sb2));
                                        if (bcmRawChainLJII == null || (list = bcmRawChainLJII.getList()) == null || (item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.first((List) list)) == null || (content = item.getContent()) == null || (page = content.getPage()) == null) {
                                            objOpt = null;
                                        } else {
                                            objOpt = page.opt("life_enter_id");
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.mob.ev.enterid.EnterIdManager", "setBCMExit", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    if ((objOpt instanceof String) && (str3 = (String) objOpt) != null) {
                                        strReplace$default = StringsKt__StringsJVMKt.replace$default(str3, "Enter_", "Exit_", false, 4, (Object) null);
                                        if (strReplace$default == null) {
                                            strReplace$default = "";
                                        }
                                    } else {
                                        strReplace$default = "";
                                    }
                                    if (fragment instanceof Activity) {
                                        C1008860cFd.LJIIZILJ(fragment, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_enter_id", strReplace$default)), null, false);
                                    } else {
                                        C1008860cFd.LJIJ(fragment, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_enter_id", strReplace$default)));
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("setBCMExit 写出ID == ");
                                    sb3.append(strReplace$default);
                                    C981310bXC.LIZ(StringBuilderCache.release(sb3));
                                    Intrinsics.checkNotNull(mapBuilder);
                                    C1002310c54.LIZJ("exit_homepage_life", mapBuilder);
                                }
                            }
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
                this.i = nearbyC2Context.getFragment();
            }
        };
    }
}
