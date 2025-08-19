package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1747070vSI;
import X.C1747100vSL;
import X.C1750190vXK;
import X.C1854520yFb;
import X.C970330bFU;
import X.C970370bFY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoClickType;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoEnterFrom;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoShowType;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatBanTipsLogic extends PriorityLogic<C970370bFY> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public C970330bFU banInfo;
    public final ReadOnlyProperty fragmentCompactApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        prepareBanTipsState();
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onBootFinished() {
        super.onBootFinished();
        C1854520yFb.LIZIZ(new ALambdaS865S0100000_34(this, 912), true);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS381S0000000_23.get$arr$(237));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatBanTipsLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(new ALambdaS907S0100000_23(this, 420));
        String enterFrom = ImBanInfoEnterFrom.MESSAGE.getValue();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1747070vSI c1747070vSI = new C1747070vSI(enterFrom, "im_message_block_notice_show");
        c1747070vSI.LIZIZ(ImBanInfoShowType.TOP_BAR);
        c1747070vSI.LIZ();
    }

    public final void dismiss() {
        List<Long> listLJ;
        IMKevaConfig.Companion.getClass();
        List<Long> imDismissBanId = C1750190vXK.LIZ().getImDismissBanId();
        if (imDismissBanId == null) {
            imDismissBanId = CollectionsKt__CollectionsKt.emptyList();
        }
        List<Long> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) imDismissBanId);
        C970330bFU c970330bFU = this.banInfo;
        if (c970330bFU != null && (listLJ = c970330bFU.LJ()) != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (!mutableList.contains(Long.valueOf(jLongValue))) {
                    mutableList.add(Long.valueOf(jLongValue));
                }
            }
        }
        while (mutableList.size() > 20) {
            mutableList.remove(0);
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setImDismissBanId(mutableList);
        requestToHide();
        C1747070vSI c1747070vSILIZ = C1747100vSL.LIZ(ImBanInfoEnterFrom.MESSAGE.getValue());
        c1747070vSILIZ.LIZIZ(ImBanInfoShowType.TOP_BAR);
        ImBanInfoClickType type = ImBanInfoClickType.CLOSE;
        Intrinsics.checkNotNullParameter(type, "type");
        c1747070vSILIZ.LIZLLL = type;
        c1747070vSILIZ.LIZ();
    }

    public final void prepareBanTipsState() {
        List<Long> listEmptyList;
        C970330bFU c970330bFULIZ = ImBanInfoManager.LIZ();
        this.banInfo = c970330bFULIZ;
        if (c970330bFULIZ == null || (listEmptyList = c970330bFULIZ.LJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        IMKevaConfig.Companion.getClass();
        List<Long> imDismissBanId = C1750190vXK.LIZ().getImDismissBanId();
        if (imDismissBanId == null) {
            imDismissBanId = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BAN, "no punish id", null);
            requestToHide();
            return;
        }
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (!imDismissBanId.contains(Long.valueOf(jLongValue))) {
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_BAN;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("new punish id ");
                sb.append(jLongValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                requestToShow();
                return;
            }
        }
        requestToHide();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBanTipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
    }
}
