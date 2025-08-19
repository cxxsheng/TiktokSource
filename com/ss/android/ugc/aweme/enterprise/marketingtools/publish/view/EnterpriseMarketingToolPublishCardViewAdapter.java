package com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view;

import X.C16ZF;
import X.C16ZS;
import X.C16ZW;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EnterpriseMarketingToolPublishCardViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C16ZW a;
    public final ArrayList<C16ZF> b;
    public final Function0<Boolean> c;
    public final Function1<List<C16ZF>, Unit> d;
    public final Function0<Unit> e;
    public final Function0<Boolean> f;
    public C16ZF g;
    public boolean h;
    public int i;
    public final List<C16ZF> j;
    public final List<String> k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size() + 1;
    }

    /* renamed from: com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter$onCreateViewHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C16ZF, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, EnterpriseMarketingToolPublishCardViewAdapter.class, "onItemClick", "onItemClick(Lcom/ss/android/ugc/aweme/commerce/MarketingToolStruct;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C16ZF c16zf) {
            invoke2(c16zf);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C16ZF p0) {
            Integer numLJ;
            Integer numLJ2;
            String strLJFF;
            Intrinsics.checkNotNullParameter(p0, "p0");
            EnterpriseMarketingToolPublishCardViewAdapter enterpriseMarketingToolPublishCardViewAdapter = (EnterpriseMarketingToolPublishCardViewAdapter) this.receiver;
            if (!CollectionsKt___CollectionsKt.contains(enterpriseMarketingToolPublishCardViewAdapter.k, p0.LJFF()) && (strLJFF = p0.LJFF()) != null) {
                ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.k).add(strLJFF);
            }
            if (!enterpriseMarketingToolPublishCardViewAdapter.f.invoke().booleanValue()) {
                if (((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).contains(p0)) {
                    ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).remove(p0);
                } else if (((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).isEmpty() || ((numLJ = ((C16ZF) ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).get(0)).LJ()) != null && numLJ.intValue() == 7 && (numLJ2 = p0.LJ()) != null && numLJ2.intValue() == 7)) {
                    ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).add(p0);
                } else {
                    ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).clear();
                    ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).add(p0);
                }
                enterpriseMarketingToolPublishCardViewAdapter.notifyDataSetChanged();
                enterpriseMarketingToolPublishCardViewAdapter.d.invoke(enterpriseMarketingToolPublishCardViewAdapter.j);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i != this.b.size()) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fbe, parent, false);
            C16ZW c16zw = this.a;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C16ZS(c16zw, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AnonymousClass1(this));
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fbf, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        final Function0<Unit> function0 = this.e;
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, function0) { // from class: X.04mu
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                Intrinsics.checkNotNullParameter(function0, "onLookMoreClick");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS40S0100000_2(function0, 1974));
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        int i3;
        String strLIZJ;
        int i4;
        EnterpriseUserInfo enterpriseUserInfo;
        String eRoleKey;
        String eRoleKey2;
        Integer numLJ;
        String strLJIIIIZZ;
        EnterpriseUserInfo enterpriseUserInfo2;
        EnterpriseUserInfo enterpriseUserInfo3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C16ZS) {
            C16ZF struct = this.b.get(i);
            C16ZS c16zs = (C16ZS) holder;
            Intrinsics.checkNotNull(struct);
            boolean zContains = ((ArrayList) this.j).contains(struct);
            c16zs.getClass();
            Intrinsics.checkNotNullParameter(struct, "struct");
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hs__res_0x7f0a3645);
            String strLJIIIIZZ2 = struct.LJIIIIZZ();
            String str = "";
            if (strLJIIIIZZ2 == null) {
                strLJIIIIZZ2 = "";
            }
            textView.setText(strLJIIIIZZ2);
            Context context = textView.getContext();
            int i5 = R.color.__res_0x7f060180;
            if (zContains) {
                i2 = R.color.__res_0x7f060180;
            } else {
                i2 = R.color.TextPrimary;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hs4);
            String strLJII = struct.LJII();
            if (strLJII != null) {
                str = strLJII;
            }
            dmtTextView.setText(str);
            CharSequence text = dmtTextView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hs__res_0x7f0a3645)).setMaxLines(2);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hs__res_0x7f0a3645)).setMaxLines(1);
            }
            Context context2 = dmtTextView.getContext();
            if (!zContains) {
                i5 = R.color.__res_0x7f060198;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i5));
            View view = c16zs.itemView;
            if (zContains) {
                i3 = R.drawable.__res_0x7f081c62;
            } else {
                i3 = R.drawable.__res_0x7f081c63;
            }
            view.setBackgroundResource(i3);
            if (TiktokSkinHelper.isNightMode()) {
                if (zContains) {
                    strLIZJ = struct.LIZIZ();
                } else {
                    strLIZJ = struct.LIZ();
                }
            } else if (zContains) {
                strLIZJ = struct.LIZLLL();
            } else {
                strLIZJ = struct.LIZJ();
            }
            if (strLIZJ != null) {
                FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hsa), strLIZJ);
            } else {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hsa);
                if (zContains) {
                    i4 = R.drawable.__res_0x7f081c76;
                } else {
                    i4 = R.drawable.__res_0x7f081c77;
                }
                simpleDraweeView.setImageResource(i4);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16zs.itemView, new ACListenerS16S0200000_2(c16zs, struct, 464));
            JSONObject jSONObject = new JSONObject(c16zs.a.LJI());
            if (struct.LJFF() != null && jSONObject.optBoolean(struct.LJFF(), true)) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hse)).setVisibility(0);
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c16zs.itemView, R.id.hse)).setVisibility(8);
            }
            String eRoleKey3 = null;
            if (((ArrayList) this.j).contains(struct)) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null && (enterpriseUserInfo3 = curUser.getEnterpriseUserInfo()) != null) {
                    eRoleKey = enterpriseUserInfo3.getERoleKey();
                } else {
                    eRoleKey = null;
                }
                eventMapBuilder.appendParam("identity", eRoleKey);
                eventMapBuilder.appendParam("enter_from", "publish_video");
                eventMapBuilder.appendParam("is_star", !this.c.invoke().booleanValue() ? 1 : 0);
                eventMapBuilder.appendParam("link_type", struct.LJ());
                eventMapBuilder.appendParam(MiPushMessage.KEY_TITLE, struct.LJIIIIZZ());
                eventMapBuilder.appendParam("selected", 1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_marketing_tools_bubble_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "mobOnItemClick", "(Lcom/ss/android/ugc/aweme/commerce/MarketingToolStruct;Z)V", "0");
                if (this.g != null && !this.h) {
                    this.h = true;
                    EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                    User curUser2 = AccountProxyService.userService().getCurUser();
                    if (curUser2 != null && (enterpriseUserInfo2 = curUser2.getEnterpriseUserInfo()) != null) {
                        eRoleKey2 = enterpriseUserInfo2.getERoleKey();
                    } else {
                        eRoleKey2 = null;
                    }
                    eventMapBuilder2.appendParam("identity", eRoleKey2);
                    eventMapBuilder2.appendParam("enter_from", "publish_video");
                    eventMapBuilder2.appendParam("is_star", !this.c.invoke().booleanValue() ? 1 : 0);
                    C16ZF c16zf = this.g;
                    if (c16zf != null) {
                        numLJ = c16zf.LJ();
                    } else {
                        numLJ = null;
                    }
                    eventMapBuilder2.appendParam("link_type", numLJ);
                    C16ZF c16zf2 = this.g;
                    if (c16zf2 != null) {
                        strLJIIIIZZ = c16zf2.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    eventMapBuilder2.appendParam(MiPushMessage.KEY_TITLE, strLJIIIIZZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_default_selected_bubble_tool", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "mobOnItemClick", "(Lcom/ss/android/ugc/aweme/commerce/MarketingToolStruct;Z)V", "0");
                }
                this.i++;
            }
            EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
            User curUser3 = AccountProxyService.userService().getCurUser();
            if (curUser3 != null && (enterpriseUserInfo = curUser3.getEnterpriseUserInfo()) != null) {
                eRoleKey3 = enterpriseUserInfo.getERoleKey();
            }
            eventMapBuilder3.appendParam("identity", eRoleKey3);
            eventMapBuilder3.appendParam("enter_from", "publish_video");
            eventMapBuilder3.appendParam("is_star", !this.c.invoke().booleanValue() ? 1 : 0);
            eventMapBuilder3.appendParam("link_type", struct.LJ());
            eventMapBuilder3.appendParam(MiPushMessage.KEY_TITLE, struct.LJIIIIZZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_marketing_tools_bubble_show", eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "mobOnItemShow", "(Lcom/ss/android/ugc/aweme/commerce/MarketingToolStruct;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EnterpriseMarketingToolPublishCardViewAdapter(C16ZW marketingToolsInjection, ArrayList<C16ZF> allTools, Function0<Boolean> isNotStarAtlasUser, Function1<? super List<C16ZF>, Unit> onCardSelectionChanged, Function0<Unit> onLookMoreClick, Function0<Boolean> onItemClickIntercept) {
        Intrinsics.checkNotNullParameter(marketingToolsInjection, "marketingToolsInjection");
        Intrinsics.checkNotNullParameter(allTools, "allTools");
        Intrinsics.checkNotNullParameter(isNotStarAtlasUser, "isNotStarAtlasUser");
        Intrinsics.checkNotNullParameter(onCardSelectionChanged, "onCardSelectionChanged");
        Intrinsics.checkNotNullParameter(onLookMoreClick, "onLookMoreClick");
        Intrinsics.checkNotNullParameter(onItemClickIntercept, "onItemClickIntercept");
        this.a = marketingToolsInjection;
        this.b = allTools;
        this.c = isNotStarAtlasUser;
        this.d = onCardSelectionChanged;
        this.e = onLookMoreClick;
        this.f = onItemClickIntercept;
        this.j = new ArrayList();
        this.k = new ArrayList();
    }
}
