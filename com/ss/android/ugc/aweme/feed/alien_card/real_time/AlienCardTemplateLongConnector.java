package com.ss.android.ugc.aweme.feed.alien_card.real_time;

import X.C1674220tYn;
import X.C1675600tb1;
import X.C1677540te9;
import X.C1678310tfO;
import X.C938680aQR;
import X.InterfaceC1659530tB6;
import X.InterfaceC2257751DIk;
import X.InterfaceC938860aQj;
import X.InterfaceC944980aab;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateByteLinkEnterForegroundSubscribe;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes28.dex */
public final class AlienCardTemplateLongConnector {
    public Function0<? extends InterfaceC1659530tB6> LIZ;
    public Function2<? super AlienCardTemplateRefreshMessage, ? super Aweme, Unit> LIZIZ;
    public volatile boolean LIZJ;
    public volatile List<? extends Aweme> LIZLLL;
    public final C1678310tfO LJ;
    public final C1677540te9 LJFF;
    public final AlienCardTemplateLongConnector$onDecodePayloadListener$1 LJI;

    public final void LIZJ() {
        LIZ(new AlienCardTemplateLongConnector$onCardInsert$1(this, null));
    }

    public final void LIZIZ() {
        Lazy lazy = AlienCardTemplateByteLinkEnterForegroundSubscribe.LIZ;
        if (!((Boolean) AlienCardTemplateByteLinkEnterForegroundSubscribe.LIZ.getValue()).booleanValue()) {
            return;
        }
        LIZ(new AlienCardTemplateLongConnector$onAppEnterForeground$1(this, null));
    }

    public final void LJ() {
        this.LIZJ = false;
        MessagePlatform.LIZ().LIZJ(this.LJI);
        MessagePlatform.LIZ().LJFF("feed_card");
        this.LIZ = AFLambdaS331S0000000_33.get$arr$(222);
        this.LIZIZ = AFLambdaS446S0000000_33.get$arr$(21);
    }

    public final List<Aweme> LJFF() {
        InterfaceC1659530tB6 interfaceC1659530tB6Invoke = this.LIZ.invoke();
        if (interfaceC1659530tB6Invoke == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Aweme> listV3 = interfaceC1659530tB6Invoke.feedDataContext().v3();
        int currentPosition = interfaceC1659530tB6Invoke.feedDataContext().getCurrentPosition();
        C1674220tYn.LIZ.getClass();
        List<Aweme> listLIZ = C1674220tYn.LIZ(currentPosition, listV3);
        this.LIZLLL = listLIZ;
        return listLIZ;
    }

    public final void LIZLLL(boolean z) {
        LIZ(new AlienCardTemplateLongConnector$onDataResult$1(this, z, null));
    }

    public final void LIZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Fragment fragmentP;
        LifecycleCoroutineScope lifecycleScope;
        InterfaceC1659530tB6 interfaceC1659530tB6Invoke = this.LIZ.invoke();
        if (interfaceC1659530tB6Invoke == null || (fragmentP = interfaceC1659530tB6Invoke.getFragmentP()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentP)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, function2, 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tfO] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0te9] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector$onDecodePayloadListener$1] */
    public AlienCardTemplateLongConnector(Function0<? extends InterfaceC1659530tB6> feedContextProvider, Function2<? super AlienCardTemplateRefreshMessage, ? super Aweme, Unit> onReceiveMessageListener) {
        Intrinsics.checkNotNullParameter(feedContextProvider, "feedContextProvider");
        Intrinsics.checkNotNullParameter(onReceiveMessageListener, "onReceiveMessageListener");
        this.LIZ = feedContextProvider;
        this.LIZIZ = onReceiveMessageListener;
        this.LJ = new InterfaceC2257751DIk() { // from class: X.0tfO
            @Override // X.InterfaceC2257751DIk
            public final void LIZ() {
                Set<String> set = C1675600tb1.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterFailure: reason: ");
                sb.append("ws timeout");
                C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "homepage_hot");
            }

            @Override // X.InterfaceC2257751DIk
            public final void LIZIZ(boolean z) {
                Set<String> set = C1675600tb1.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterSuccess: byWS: ");
                sb.append(z);
                C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "homepage_hot");
            }
        };
        this.LJFF = new InterfaceC938860aQj() { // from class: X.0te9
            @Override // X.InterfaceC938860aQj
            public final Object LIZ(String method, byte[] payload) {
                boolean z;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (payload.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || !Intrinsics.areEqual(method, "WebcastFeedCardRefreshMessage")) {
                    return null;
                }
                C1674220tYn.LIZ.getClass();
                try {
                    objCreateFailure = AlienCardTemplateRefreshMessage.LJI.parseFrom(payload);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.real_time.AlienCardTemplateRealTimeHelper", "parseRefreshMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Set<String> set = C1675600tb1.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseRefreshMessage but failed: ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "homepage_hot");
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    return null;
                }
                return objCreateFailure;
            }
        };
        this.LJI = new InterfaceC944980aab() { // from class: com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector$onDecodePayloadListener$1
            @Override // X.InterfaceC944980aab
            public final void LIZ(C938680aQR payload) {
                AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage;
                Intrinsics.checkNotNullParameter(payload, "payload");
                Object obj = payload.LIZ;
                if ((obj instanceof AlienCardTemplateRefreshMessage) && (alienCardTemplateRefreshMessage = (AlienCardTemplateRefreshMessage) obj) != null) {
                    AlienCardTemplateLongConnector alienCardTemplateLongConnector = this.LIZ;
                    alienCardTemplateLongConnector.LIZ(new AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1(alienCardTemplateLongConnector, alienCardTemplateRefreshMessage, null));
                } else {
                    C1675600tb1.LJIILJJIL(null, "onDecodedPayload but message is null", "homepage_hot");
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.String r23, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r24) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector.LJI(java.lang.String, java.util.List):void");
    }
}
