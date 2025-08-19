package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite;

import X.C0FEA;
import X.C0LU6;
import X.C0LUB;
import X.C0LUG;
import X.C0MQE;
import X.C0MR6;
import X.C0MR9;
import X.C1749790vWg;
import X.C1839300xr3;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841540xuf;
import X.C1841790xv4;
import X.C1841830xv8;
import X.C1842120xvb;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C572400MQh;
import X.C572480MQp;
import X.InterfaceC572490MQq;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSearchEmptyViewFactoryKt;
import com.ss.android.ugc.aweme.im.picker.params.TitleLeftRenderState;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes31.dex */
public final class PublicGroupChoosePickerLauncher extends C1841170xu4 {
    public final Function1<IMConversation, Unit> d;
    public boolean e;
    public final MutableStateFlow<C1839300xr3> f;

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        return null;
    }

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final C1841830xv8 LJIJJLI() {
        return new C1841830xv8(false);
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new C1749790vWg(new PublicGroupChoosePickerLauncher$onGetCellRender$1(this));
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = false;
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        C1841250xuC c1841250xuC = new C1841250xuC(null, null, null, null, 1023);
        c1841250xuC.LIZLLL = Integer.valueOf(C1841540xuf.LIZIZ);
        return c1841250xuC;
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        return new C1843620xy1(C0FEA.LIZ(R.string.__res_0x7f114692), new InterfaceC572490MQq(this) { // from class: X.0xos
            public final MutableStateFlow LIZ;

            @Override // X.InterfaceC572490MQq
            public final void LIZ(InterfaceC1838040xp1 interfaceC1838040xp1, List<C1842120xvb> selectedList) {
                Intrinsics.checkNotNullParameter(selectedList, "selectedList");
            }

            @Override // X.InterfaceC572490MQq
            public final MutableStateFlow getStyle() {
                return this.LIZ;
            }

            {
                this.LIZ = this.f;
            }
        }, null, TitleLeftRenderState.LEFT_EMPTY, 472);
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZIZ = AFLambdaS426S0000000_13.get$arr$(27);
        c1841790xv4.LIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZ = GroupMemberCommonSearchEmptyViewFactoryKt.LIZ;
        c1841790xv4.LIZIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0LUG(new C0LU6<IMConversation>() { // from class: X.0xlu
            @Override // X.C0LU6
            public final void onInit() {
            }

            @Override // X.C0LU6
            public final void onRelease() {
            }

            @Override // X.C0LU6
            public final Unit LIZIZ() {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Unit LIZJ() {
                return Unit.INSTANCE;
            }

            public static IMConversation LJI(SelfFansGroup selfFansGroup) {
                int iIntValue;
                String string;
                if (selfFansGroup == null) {
                    return null;
                }
                IMConversation iMConversation = new IMConversation();
                iMConversation.setConversationId(String.valueOf(selfFansGroup.LJFF()));
                iMConversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                iMConversation.setConversationName(selfFansGroup.LJII());
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(selfFansGroup.LJI()));
                iMConversation.setConversationAvatar(urlModel);
                Integer numLJIIIIZZ = selfFansGroup.LJIIIIZZ();
                if (numLJIIIIZZ != null) {
                    iIntValue = numLJIIIIZZ.intValue();
                } else {
                    iIntValue = 0;
                }
                iMConversation.setConversationMemberCount(iIntValue);
                String strLJ = "";
                if (TextUtils.isEmpty(selfFansGroup.LIZLLL())) {
                    string = "";
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113df5, selfFansGroup.LIZLLL());
                }
                iMConversation.setGroupLimitDetail(string);
                if (!TextUtils.isEmpty(selfFansGroup.LJ())) {
                    strLJ = selfFansGroup.LJ();
                }
                iMConversation.setConversationDesc(strLJ);
                return iMConversation;
            }

            @Override // X.C0LU6
            public final Object LIZLLL(List list, Continuation continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Object LJ(String str, List<? extends IMConversation> list, Continuation<? super C0LUF<IMConversation>> continuation) throws Exception {
                C0MQB.LIZIZ();
                throw null;
            }

            @Override // X.C0LU6
            public final Object LJFF(int i, long j, Continuation continuation) {
                boolean zBooleanValue;
                long jLongValue;
                List<SelfFansGroup> listEmptyList;
                ArrayList arrayList2;
                String displayName;
                Long nextCursor;
                Boolean hasMore;
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                try {
                    SelfFansGroupResponse selfFansGroupResponseLJIILLIIL = C1754270vdu.LIZLLL().LJIILLIIL(Boxing.boxLong(j), Boxing.boxInt(2));
                    if (selfFansGroupResponseLJIILLIIL != null && (hasMore = selfFansGroupResponseLJIILLIIL.getHasMore()) != null) {
                        zBooleanValue = hasMore.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (selfFansGroupResponseLJIILLIIL != null && (nextCursor = selfFansGroupResponseLJIILLIIL.getNextCursor()) != null) {
                        jLongValue = nextCursor.longValue();
                    } else {
                        jLongValue = Long.MAX_VALUE;
                    }
                    if (selfFansGroupResponseLJIILLIIL == null || (listEmptyList = selfFansGroupResponseLJIILLIIL.getGroupList()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                    Iterator<T> it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(LJI((SelfFansGroup) it.next()));
                    }
                    List<IMConversation> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList3);
                    IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
                    StringBuilder sb = new StringBuilder();
                    sb.append("PublicGroup panel load success hasMore:");
                    sb.append(zBooleanValue);
                    sb.append(" nextCursor:");
                    sb.append(jLongValue);
                    sb.append(" publicGroup");
                    if (listFilterNotNull != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                        for (IMConversation iMConversation : listFilterNotNull) {
                            if (iMConversation != null) {
                                displayName = iMConversation.getDisplayName();
                            } else {
                                displayName = null;
                            }
                            arrayList2.add(displayName);
                        }
                    } else {
                        arrayList2 = null;
                    }
                    sb.append(arrayList2);
                    IMLog2.LJIIJ(iMModuleTag, sb.toString(), null);
                    C0LUA c0lua = new C0LUA(listFilterNotNull, zBooleanValue, jLongValue);
                    Result.m1866constructorimpl(c0lua);
                    safeContinuation.resumeWith(c0lua);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.inv.dat3.SelfPublicGroupDataSource", "olo", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag2 = IMModuleTag.CONTACT_PICKER;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PublicGroup panel load error ");
                    sb2.append(e.getMessage());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    C0LUA c0lua2 = new C0LUA(CollectionsKt__CollectionsKt.emptyList(), false, 0L, e);
                    Result.m1866constructorimpl(c0lua2);
                    safeContinuation.resumeWith(c0lua2);
                }
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return orThrow;
            }

            @Override // X.C0LU6
            public final Object LIZ(int i, String str, long j, Continuation continuation) throws Exception {
                C0MQB.LIZ();
                throw null;
            }
        }, null, null, new C0LUB<IMConversation, C1842120xvb>() { // from class: X.0xva
            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, IMConversation iMConversation, Continuation<? super C1842120xvb> continuation) {
                IMConversation iMConversation2 = iMConversation;
                String singleId = iMConversation2.getSingleId();
                Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
                return new C1842120xvb(singleId, null, iMConversation2, new C1842150xve(iMConversation2.getConversationAvatar(), (C1838640xpz) null, iMConversation2.getConversationName(), iMConversation2.getConversationDesc(), (C1838600xpv) null, 50), 114);
            }
        }, 30000, 30000, 70));
        return new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", arrayList, null, null, 12)), null, 14);
    }

    @Override // X.C1841170xu4
    public final void onDestroy() {
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublicGroup panel destory isClickCell");
        sb.append(this.e);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!this.e) {
            this.d.invoke(null);
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublicGroupChoosePickerLauncher(Function1<? super IMConversation, Unit> onCellClick) {
        Intrinsics.checkNotNullParameter(onCellClick, "onCellClick");
        this.d = onCellClick;
        this.f = StateFlowKt.MutableStateFlow(new C1839300xr3());
    }
}
