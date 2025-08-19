package com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup;

import X.C1358480lLX;
import X.C1446705eg;
import X.C1448305ew;
import X.C1831510xeU;
import X.C1832600xgF;
import X.C1832810xga;
import X.C1866710yZG;
import X.C963760b4t;
import X.InterfaceC390600FDb;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateSettingBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.GroupDetailApi;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.MemberLimitDataResponse;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ServiceGroupCreateChooseMemberLimitBlock extends PublicGroupCreateSettingBlock implements InterfaceC390600FDb {
    public final C1832810xga A;
    public final C963760b4t B;
    public final String C;
    public final MutableLiveData<ChooseMemberLimitData> D;
    public final Lazy E;
    public final MutableLiveData<Boolean> F;
    public final MutableLiveData<Boolean> G;
    public int H;
    public ChooseMemberLimitData I;

    /* renamed from: J, reason: collision with root package name */
    public DuxTextView f10609J;
    public DuxTextView K;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateSettingBlock, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return new Pair<>(ServiceGroupCreateChooseMemberLimitBlock.class, this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        this.D.observe(this, new C1448305ew(new ALambdaS920S0100000_36(this, 173)));
        ((C1832600xgF) this.E.getValue()).a.observe(this, new C1448305ew(new ALambdaS886S0100000_2(this, 251)));
        final C1832600xgF c1832600xgF = (C1832600xgF) this.E.getValue();
        String groupType = this.C;
        c1832600xgF.getClass();
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        GroupDetailApi.LIZ.getClass();
        C1831510xeU.LIZJ(GroupDetailApi.Companion.LIZIZ.getValue().getMemberModuleInfo(groupType).retryWhen(new C1358480lLX()), new ApiObserver<MemberLimitDataResponse>() { // from class: X.0xgE
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(MemberLimitDataResponse memberLimitDataResponse) {
                c1832600xgF.a.setValue(memberLimitDataResponse);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
            }
        }, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        DuxTextView duxTextView;
        String strLIZIZ;
        super.onCreate();
        View viewLJIILJJIL = LJIILJJIL();
        C963760b4t c963760b4tLIZLLL = CreatePublicGroupPanelSettings.LIZLLL(LJIILLIIL().LIZLLL());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id._0o__res_0x7f0aadcd);
        if (textView != null) {
            if (c963760b4tLIZLLL != null) {
                strLIZIZ = c963760b4tLIZLLL.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            textView.setText(strLIZIZ);
        }
        this.f10609J = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.r7z);
        this.K = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.b8p);
        C963760b4t c963760b4t = this.B;
        if (c963760b4t != null && Intrinsics.areEqual(c963760b4t.LIZ(), Boolean.TRUE) && (duxTextView = this.K) != null) {
            duxTextView.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String groupType;
        List<C1446705eg> rules;
        MemberLimitDataResponse value = ((C1832600xgF) this.E.getValue()).a.getValue();
        if (value != null) {
            ChooseMemberLimitData chooseMemberLimitData = this.I;
            if (chooseMemberLimitData != null && chooseMemberLimitData.getTipsWarning() && this.H == 0) {
                this.H = 1;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("group_category", "2");
                ChooseMemberLimitData chooseMemberLimitData2 = this.I;
                ArrayList arrayList = null;
                if (chooseMemberLimitData2 != null) {
                    groupType = chooseMemberLimitData2.getGroupType();
                } else {
                    groupType = null;
                }
                pairArr[1] = TuplesKt.to("group_type", groupType);
                ChooseMemberLimitData chooseMemberLimitData3 = this.I;
                if (chooseMemberLimitData3 != null && (rules = chooseMemberLimitData3.getRules()) != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rules, 10));
                    Iterator<T> it = rules.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C1446705eg) it.next()).LIZJ());
                    }
                }
                pairArr[2] = TuplesKt.to("unsatisfied_condition_list", String.valueOf(arrayList));
                C1866710yZG.LJFF("service_group_upgrade_fail", MapsKt__MapsKt.mapOf(pairArr));
            }
            this.A.LJJJIL(new ALambdaS527S0200000_2(value, this, 43));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ(com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r7) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock.LJJJ(com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData):void");
    }

    public ServiceGroupCreateChooseMemberLimitBlock(C1832810xga rootBlock, C963760b4t c963760b4t) {
        Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
        this.A = rootBlock;
        this.B = c963760b4t;
        this.C = "1900";
        this.D = new MutableLiveData<>();
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 312));
        Boolean bool = Boolean.TRUE;
        this.F = new MutableLiveData<>(bool);
        this.G = new MutableLiveData<>(bool);
    }
}
