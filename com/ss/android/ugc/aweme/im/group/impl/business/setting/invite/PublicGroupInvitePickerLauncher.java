package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite;

import X.AbstractC1123630fEk;
import X.C0LU6;
import X.C0LUB;
import X.C0LUG;
import X.C0MQE;
import X.C0MQR;
import X.C0MR9;
import X.C1123620fEj;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841370xuO;
import X.C1841790xv4;
import X.C1842120xvb;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C572400MQh;
import X.C572480MQp;
import X.C817760Vvn;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.datasource.InviteFansDataSource;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSearchEmptyViewFactoryKt;
import com.ss.android.ugc.aweme.im.picker.params.SearchType;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupInvitePickerLauncher extends C1841170xu4 {
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new PublicGroupInviteButtonCellRender(this.d);
    }

    @Override // X.C1841170xu4
    public final C0MQR LJIILL() {
        return new DefaultHeadRender();
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        C1841250xuC c1841250xuC = new C1841250xuC(null, null, null, null, 1023);
        c1841250xuC.LIZLLL = null;
        return c1841250xuC;
    }

    @Override // X.C1841170xu4
    public final Map<String, String> LJIILLIIL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page", "PublicGroupInvitePickerLauncher"));
    }

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        return new C1843580xxx(SearchType.WIDEN, null, C817760Vvn.LJFF(R.string.__res_0x7f11469e), true, null, null, null, false, 8086);
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11469f);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return new C1843620xy1(strLJFF, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZIZ = new ALambdaS973S0100000_36(this, 13);
        c1841790xv4.LIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZ = GroupMemberCommonSearchEmptyViewFactoryKt.LIZ;
        c1841790xv4.LIZIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        C1841370xuO c1841370xuO;
        final String str = this.d;
        C0LUB<IMContact, C1842120xvb> c0lub = new C0LUB<IMContact, C1842120xvb>(str) { // from class: X.0xvW
            {
                Intrinsics.checkNotNullParameter(str, "conversationId");
            }

            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
            @Override // X.C0LUB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(X.C0LUJ r16, com.ss.android.ugc.aweme.im.service.model.IMContact r17, kotlin.coroutines.Continuation<? super X.C1842120xvb> r18) {
                /*
                    r15 = this;
                    r12 = r17
                    com.ss.android.ugc.aweme.im.service.model.IMContact r12 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r12
                    java.lang.String r10 = r12.getSingleId()
                    java.lang.String r0 = "getSingleId(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
                    r4 = 1
                    r3 = 0
                    if (r16 == 0) goto L71
                    boolean r0 = r16.LIZ()
                    if (r0 != r4) goto L71
                    r0 = 1
                L18:
                    r2 = 5
                    if (r0 != 0) goto L29
                    int r1 = r12.getType()
                    if (r1 == r4) goto L6a
                    r0 = 2
                    if (r1 == r0) goto L6a
                    if (r1 == r2) goto L59
                    r0 = 6
                    if (r1 == r0) goto L59
                L29:
                    java.lang.String r11 = ""
                L2b:
                    com.ss.android.ugc.aweme.base.model.UrlModel r4 = r12.getDisplayAvatar()
                    r5 = 0
                    java.lang.String r6 = r12.getDisplayName()
                    if (r16 == 0) goto L57
                    java.lang.String r1 = r16.LJ()
                    if (r1 == 0) goto L57
                    X.0xpv r8 = new X.0xpv
                    X.0xpu r0 = new X.0xpu
                    r0.<init>(r1, r3)
                    r8.<init>(r3, r0, r5, r2)
                L46:
                    r9 = 42
                    X.0xve r3 = new X.0xve
                    r7 = r5
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    r14 = 112(0x70, float:1.57E-43)
                    X.0xvb r9 = new X.0xvb
                    r13 = r3
                    r9.<init>(r10, r11, r12, r13, r14)
                    return r9
                L57:
                    r8 = r5
                    goto L46
                L59:
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r0)
                    r0 = r12
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
                    java.lang.String r11 = r0.getInitialLetter()
                    if (r11 != 0) goto L2b
                    java.lang.String r11 = "#"
                    goto L2b
                L6a:
                    com.ss.android.ugc.aweme.im.picker.params.provided.DefaultConfig$HeadEnum r0 = com.ss.android.ugc.aweme.im.picker.params.provided.DefaultConfig.HeadEnum.RECENT
                    java.lang.String r11 = r0.getHeadId()
                    goto L2b
                L71:
                    r0 = 0
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1842070xvW.LIZ(X.0LUJ, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        };
        AbstractC1123630fEk[] abstractC1123630fEkArr = new AbstractC1123630fEk[2];
        String inviteFollowEachOtherPageName = this.e;
        Intrinsics.checkNotNullExpressionValue(inviteFollowEachOtherPageName, "inviteFollowEachOtherPageName");
        C0LU6<IMContact> c0lu6 = new C0LU6<IMContact>() { // from class: X.0Egx
            public final InterfaceC375380Egv LIZ = C1839270xr0.LIZIZ.LIZIZ();

            @Override // X.C0LU6
            public final void onInit() {
            }

            @Override // X.C0LU6
            public final Unit LIZIZ() {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Unit LIZJ() {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final void onRelease() {
                this.LIZ.LJFF();
                this.LIZ.LIZJ();
            }

            @Override // X.C0LU6
            public final Object LIZLLL(List list, Continuation continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Object LJ(String str2, List<? extends IMContact> list, Continuation<? super C0LUF<IMContact>> continuation) {
                return new C0LUF(str2, CollectionsKt__CollectionsKt.emptyList(), false, 0L);
            }

            @Override // X.C0LU6
            public final Object LJFF(final int i, final long j, Continuation continuation) {
                IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "InviteFollowEachOtherDataSource onLoad", null);
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                this.LIZ.LJ(new InterfaceC1845330y0m<IMContact>() { // from class: X.0Eh0
                    @Override // X.InterfaceC1845330y0m
                    public final void d6(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                    }

                    @Override // X.InterfaceC1845330y0m
                    public final void onLoadError(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Continuation<C0LUA<IMContact>> continuation2 = safeContinuation;
                        C0LUA c0lua = new C0LUA(CollectionsKt__CollectionsKt.emptyList(), false, 0L, t2);
                        Result.m1866constructorimpl(c0lua);
                        continuation2.resumeWith(c0lua);
                    }

                    @Override // X.InterfaceC1845330y0m
                    public final void Dh(List<IMContact> list, boolean z) {
                        Intrinsics.checkNotNullParameter(list, "list");
                    }

                    @Override // X.InterfaceC1845330y0m
                    public final void CO(List<IMContact> list, boolean z) {
                        Intrinsics.checkNotNullParameter(list, "list");
                        Continuation<C0LUA<IMContact>> continuation2 = safeContinuation;
                        C0LUA c0lua = new C0LUA(list, z, j + i, null);
                        Result.m1866constructorimpl(c0lua);
                        continuation2.resumeWith(c0lua);
                    }
                });
                if (j == 0) {
                    this.LIZ.refreshData();
                } else {
                    this.LIZ.LIZLLL();
                }
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return orThrow;
            }

            @Override // X.C0LU6
            public final Object LIZ(int i, final String str2, long j, Continuation continuation) {
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                this.LIZ.LIZIZ(new InterfaceC1845380y0r() { // from class: X.0Egy
                    @Override // X.InterfaceC1845380y0r
                    public final void D2(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Continuation<C0LUF<IMContact>> continuation2 = safeContinuation;
                        C0LUF c0luf = new C0LUF(str2, CollectionsKt__CollectionsKt.emptyList(), false, 0L, t2);
                        Result.m1866constructorimpl(c0luf);
                        continuation2.resumeWith(c0luf);
                    }

                    @Override // X.InterfaceC1845380y0r
                    public final void LLI(String keyword, List list) {
                        Intrinsics.checkNotNullParameter(list, "list");
                        Intrinsics.checkNotNullParameter(keyword, "keyword");
                        Continuation<C0LUF<IMContact>> continuation2 = safeContinuation;
                        C0LUF c0luf = new C0LUF(keyword, list, false, 0L);
                        Result.m1866constructorimpl(c0luf);
                        continuation2.resumeWith(c0luf);
                    }
                });
                this.LIZ.search(str2);
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return orThrow;
            }
        };
        if (IMSharePanelMuteGroupSortExp.LIZIZ()) {
            c1841370xuO = new C1841370xuO();
        } else {
            c1841370xuO = null;
        }
        abstractC1123630fEkArr[0] = new C572400MQh(inviteFollowEachOtherPageName, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(c0lu6, null, c1841370xuO, c0lub, 0, 0, 114)), null, null, 12);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11469a);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        String inviteFollowerAllPageName = this.f;
        Intrinsics.checkNotNullExpressionValue(inviteFollowerAllPageName, "inviteFollowerAllPageName");
        String inviteFollowerVipPageName = this.g;
        Intrinsics.checkNotNullExpressionValue(inviteFollowerVipPageName, "inviteFollowerVipPageName");
        String inviteFollowerFansClubPageName = this.h;
        Intrinsics.checkNotNullExpressionValue(inviteFollowerFansClubPageName, "inviteFollowerFansClubPageName");
        abstractC1123630fEkArr[1] = new C1123620fEj(strLJFF, CollectionsKt__CollectionsKt.listOf((Object[]) new C572400MQh[]{new C572400MQh(inviteFollowerAllPageName, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new InviteFansDataSource(5), null, null, c0lub, 0, 0, 118)), null, null, 12), new C572400MQh(inviteFollowerVipPageName, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new InviteFansDataSource(7), null, null, c0lub, 0, 0, 118)), null, null, 12), new C572400MQh(inviteFollowerFansClubPageName, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new InviteFansDataSource(6), null, null, c0lub, 0, 0, 118)), null, null, 12)}));
        return new C0MQE(CollectionsKt__CollectionsKt.listOf((Object[]) abstractC1123630fEkArr), null, 14);
    }

    public PublicGroupInvitePickerLauncher(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.d = conversationId;
        this.e = C817760Vvn.LJFF(R.string.__res_0x7f114699);
        this.f = C817760Vvn.LJFF(R.string.__res_0x7f11469b);
        this.g = C817760Vvn.LJFF(R.string.__res_0x7f11469d);
        this.h = C817760Vvn.LJFF(R.string.__res_0x7f11469c);
    }
}
