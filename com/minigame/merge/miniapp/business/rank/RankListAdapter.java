package com.minigame.merge.miniapp.business.rank;

import X.C08O0;
import X.C0J9U;
import X.C1808890x40;
import X.C1808910x42;
import X.C1808920x43;
import X.C1808930x44;
import X.C1808940x45;
import X.C1809000x4B;
import X.C1809010x4C;
import X.C1809020x4D;
import X.C482310Ip0;
import X.RunnableC1809040x4F;
import Y.ACListenerS42S0100000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.business.rank.RankListAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RankListAdapter extends RecyclerView.Adapter<C08O0> {
    public final BdpAppContext a;
    public final C1808920x43 b;
    public final C1809000x4B c;
    public final Lazy d;
    public final List<C1808910x42> e;
    public boolean f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.e.size() == 0) {
            return 1;
        }
        if (this.e.size() < 4) {
            return 4;
        }
        return this.e.size();
    }

    public final void LLLLIL() {
        Object objValueOf;
        String str;
        C1809020x4D c1809020x4D = this.b.LIZLLL;
        if (c1809020x4D == null) {
            objValueOf = "0";
        } else {
            objValueOf = Integer.valueOf(c1809020x4D.LIZLLL());
        }
        if (Intrinsics.areEqual(objValueOf, "0")) {
            str = "     ";
        } else if (Intrinsics.areEqual(this.b.LIZ, "all")) {
            String string = ResUtils.getString(R.string.__res_0x7f11583c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.mgl_rank_list_invite_msg_all)");
            str = String.format(string, Arrays.copyOf(new Object[]{objValueOf}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String string2 = ResUtils.getString(R.string.__res_0x7f11583d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.mgl_r…k_list_invite_msg_friend)");
            str = String.format(string2, Arrays.copyOf(new Object[]{objValueOf}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        ((ShareService) this.a.getService(ShareService.class)).shareAppMessage(new ShareAppMessageEntity("invite", str, str, null, "18ym6avavj42i11gjt", null, null, null, null, false, new JSONObject().put("launch_from", "game_ranklist")), "hello", new ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError>() { // from class: X.0wNz
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onSuccess(SandboxJsonObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
            }
        });
    }

    public final void LLLLJI(String str) {
        BdpAppContext bdpAppContext = this.a;
        C1808920x43 c1808920x43 = this.b;
        String str2 = c1808920x43.LIZ;
        String strLIZ = c1808920x43.LIZ();
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new RunnableC1809040x4F(bdpAppContext, str2, strLIZ, str), ThreadPools.defaults(), true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int size = this.e.size();
        if (size == 0) {
            return R.layout.__res_0x7f0d2494;
        }
        if (size < 4) {
            if (i == 3) {
                return R.layout.__res_0x7f0d2498;
            }
            if (i < size) {
                return R.layout.__res_0x7f0d2495;
            }
            return R.layout.__res_0x7f0d2493;
        }
        if (i != getItemCount() - 1 || this.f) {
            return R.layout.__res_0x7f0d2495;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C08O0 holder = (C08O0) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C1808910x42) CollectionsKt___CollectionsKt.getOrNull(this.e, i), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a.getApplicationContext().getApplicationContext());
        if (i == R.layout.__res_0x7f0d2494) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2494, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflater\n               …st_invite, parent, false)");
            return new C08O0(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.08Nz
                public final Button a;
                public final /* synthetic */ RankListAdapter b;

                @Override // X.C08O0
                public final void h2(C1808910x42 c1808910x42, int i2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS42S0100000_4(this.b, 124));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    this.b = this;
                    this.a = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qwd);
                }
            };
        }
        if (i == R.layout.__res_0x7f0d2498) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2498, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflater.inflate(\n      …  false\n                )");
            return new C08O0(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.08Ny
                public final Button a;
                public final /* synthetic */ RankListAdapter b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    this.b = this;
                    this.a = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.qvc);
                }

                @Override // X.C08O0
                public final void h2(C1808910x42 c1808910x42, int i2) {
                    Button button = this.a;
                    if (button != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS42S0100000_4(this.b, 123));
                    }
                }
            };
        }
        if (i == R.layout.__res_0x7f0d2493) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2493, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflater.inflate(\n      …  false\n                )");
            return new C08O0(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.08Ny
                public final Button a;
                public final /* synthetic */ RankListAdapter b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                    this.b = this;
                    this.a = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.qvc);
                }

                @Override // X.C08O0
                public final void h2(C1808910x42 c1808910x42, int i2) {
                    Button button = this.a;
                    if (button != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS42S0100000_4(this.b, 123));
                    }
                }
            };
        }
        if (i == this.e.size()) {
            final int size = (this.e.size() / C1808940x45.LIZ()) + 1;
            RankListRequester rankListRequester = (RankListRequester) this.d.getValue();
            C1809000x4B request = this.c;
            rankListRequester.getClass();
            Intrinsics.checkNotNullParameter(request, "request");
            rankListRequester.LIZ(C1809000x4B.LIZ(request, null, size, 223)).map(new Function2<Flow, NetResult<C1809010x4C>, Unit>() { // from class: com.minigame.merge.miniapp.business.rank.RankListAdapter$loadNextPage$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, NetResult<C1809010x4C> netResult) {
                    boolean z;
                    Flow map = flow;
                    NetResult<C1809010x4C> netResult2 = netResult;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(netResult2, "netResult");
                    C1809010x4C c1809010x4C = netResult2.data;
                    if (c1809010x4C != null) {
                        final RankListAdapter rankListAdapter = this.this$0;
                        int i2 = size;
                        C1808920x43 c1808920x43LIZ = C1808930x44.LIZ(c1809010x4C, rankListAdapter.b.LIZ);
                        if (rankListAdapter.e.size() % C1808940x45.LIZ() <= 0 && i2 > rankListAdapter.e.size() / C1808940x45.LIZ()) {
                            List<C1808910x42> list = c1808920x43LIZ.LIZJ;
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    rankListAdapter.e.add(it.next());
                                }
                            }
                            if (rankListAdapter.e.size() >= rankListAdapter.b.LJ) {
                                z = true;
                            } else {
                                z = false;
                            }
                            rankListAdapter.f = z;
                            C0J9U.LIZLLL(new Runnable() { // from class: X.0x46
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    rankListAdapter.notifyDataSetChanged();
                                }
                            }, true);
                        }
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            }).start(null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2495, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflater.inflate(\n      …lse\n                    )");
            return new C1808890x40(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2495, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflater.inflate(\n      …  false\n                )");
        return new C1808890x40(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
    }

    public RankListAdapter(BdpAppContext appContext, C1808920x43 rankListDataContent, C1809000x4B request) {
        boolean z;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(rankListDataContent, "rankListDataContent");
        Intrinsics.checkNotNullParameter(request, "request");
        this.a = appContext;
        this.b = rankListDataContent;
        this.c = request;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 208));
        List<C1808910x42> list = rankListDataContent.LIZJ;
        List<C1808910x42> arrayList = (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) ? new ArrayList<>() : arrayList;
        this.e = arrayList;
        if (arrayList.size() >= rankListDataContent.LJ) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }
}
