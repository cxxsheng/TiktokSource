package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1180804ct;
import X.C1358480lLX;
import X.C1831510xeU;
import X.C1832050xfM;
import X.C1832060xfN;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.ImGroupVisitNumberSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupIndicatorsResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.model.IndicatorType;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.view.GroupStatisticsInfoItemView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMemberVisitNumberBlock extends AbstractC1755130vfI<GroupMemberVisitNumberBlock> {
    public GroupStatisticsInfoItemView v;
    public GroupStatisticsInfoItemView w;
    public GroupStatisticsInfoItemView x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f7;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0eqz] */
    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        final Long lValueOf;
        final long jLongValue;
        this.v = (GroupStatisticsInfoItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.vjw);
        this.w = (GroupStatisticsInfoItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id._02__res_0x7f0ab014);
        this.x = (GroupStatisticsInfoItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id._4vp_res_0x7f0ac814);
        final C1832050xfM c1832050xfM = (C1832050xfM) this.y.getValue();
        Conversation conversationLJJIJIIJI = LJJIJIIJI();
        if (conversationLJJIJIIJI != null) {
            lValueOf = Long.valueOf(conversationLJJIJIIJI.getConversationShortId());
        } else {
            lValueOf = null;
        }
        c1832050xfM.getClass();
        ImGroupSettingApi.LIZ.getClass();
        ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        final Integer numValueOf = Integer.valueOf(((C1832060xfN) ImGroupVisitNumberSettings.LIZIZ.getValue()).LIZ());
        final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(IndicatorType.MetricTypeVisit.getValue()));
        C1831510xeU.LIZJ(imGroupSettingApiLIZ.getGroupIndicatorsInfo(new Object(jLongValue, numValueOf, listListOf) { // from class: X.0eqz

            @SerializedName("conversation_short_id")
            public final long LIZ;

            @SerializedName("period")
            public final Integer LIZIZ;

            @SerializedName("indicator_types")
            public final List<Integer> LIZJ;

            {
                Intrinsics.checkNotNullParameter(listListOf, "indicatorTypes");
                this.LIZ = jLongValue;
                this.LIZIZ = numValueOf;
                this.LIZJ = listListOf;
            }
        }).retryWhen(new C1358480lLX()), new ApiObserver<GroupIndicatorsResponse>(this) { // from class: X.0xfL
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                c1832050xfM.a.setValue(null);
                IMLog2.LIZLLL(IMModuleTag.GROUP_SETTING, "GroupStatisticsInfo error", e);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupIndicatorsResponse r5) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupIndicatorsResponse r5 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupIndicatorsResponse) r5
                    if (r5 == 0) goto L4d
                    int r0 = r5.status_code
                    if (r0 != 0) goto L4d
                    r0 = 1
                L9:
                    r3 = 0
                    if (r0 == 0) goto L45
                    X.0xfO r0 = r5.LJJLIIIJLJLI()
                    if (r0 == 0) goto L43
                    long r0 = r0.LIZ()
                    java.lang.Long r1 = java.lang.Long.valueOf(r0)
                L1a:
                    java.lang.Long r0 = r2
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L45
                    X.0xfM r0 = r3
                    androidx.lifecycle.MutableLiveData<X.0xfO> r1 = r0.a
                    X.0xfO r0 = r5.LJJLIIIJLJLI()
                    r1.setValue(r0)
                L2d:
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_SETTING
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "GroupStatisticsInfo "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r3)
                    return
                L43:
                    r1 = r3
                    goto L1a
                L45:
                    X.0xfM r0 = r3
                    androidx.lifecycle.MutableLiveData<X.0xfO> r0 = r0.a
                    r0.setValue(r3)
                    goto L2d
                L4d:
                    r0 = 0
                    goto L9
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1832040xfL.LIZJ(java.lang.Object):void");
            }
        }, new RequestControl("fetchGroupStatisticsInfo", RequestControl.ControlType.CancelLast));
        ((C1832050xfM) this.y.getValue()).a.observe(this, new C1180804ct(new ALambdaS920S0100000_36(this, 192)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberVisitNumberBlock(C0FQ7 itemData) {
        super(itemData);
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 330));
    }
}
