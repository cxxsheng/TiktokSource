package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C0FQE;
import X.C1735270v9G;
import X.C1735370v9Q;
import X.C1735380v9R;
import X.C19909112oI;
import X.C551910Ldy;
import X.InterfaceC1735440v9X;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImAutoSearchSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS10S0220000_34;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.ALambdaS4S1410000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AutoEmojiDataRepository extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(330));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(331));
    public final List<InterfaceC1735440v9X> c = new ArrayList();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 237));

    public final void Yk1(InterfaceC1735440v9X listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).add(listener);
        }
    }

    public final void al1(C1735270v9G c1735270v9G) {
        Iterator<InterfaceC1735440v9X> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1735270v9G);
        }
    }

    public final void bl1(InterfaceC1735440v9X listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).remove(listener);
        }
    }

    public final void Zk1(final C551910Ldy request, final String enterFrom, C1735370v9Q techMonitor) {
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(techMonitor, "techMonitor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshGif: keyword=");
        sb.append(request.LIZ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (request.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((CompositeDisposable) this.a.getValue()).clear();
            C1735270v9G c1735270v9G = new C1735270v9G();
            c1735270v9G.LIZ = enterFrom;
            AutoEmojiFetchStatus autoEmojiFetchStatus = AutoEmojiFetchStatus.DEFAULT;
            Intrinsics.checkNotNullParameter(autoEmojiFetchStatus, "<set-?>");
            c1735270v9G.LIZIZ = autoEmojiFetchStatus;
            al1(c1735270v9G);
            return;
        }
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            return;
        }
        if (request.LIZ.length() > ImAutoSearchSettings.LIZ()) {
            C1735270v9G c1735270v9G2 = new C1735270v9G();
            String str = request.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1735270v9G2.LIZJ = str;
            c1735270v9G2.LIZ = enterFrom;
            AutoEmojiFetchStatus autoEmojiFetchStatus2 = AutoEmojiFetchStatus.FETCH_FAIL;
            Intrinsics.checkNotNullParameter(autoEmojiFetchStatus2, "<set-?>");
            c1735270v9G2.LIZIZ = autoEmojiFetchStatus2;
            al1(c1735270v9G2);
            return;
        }
        IMLog.LIZIZ("Auto_Emoji", "fetchRequest do real search");
        boolean z2 = request.LJIIIIZZ;
        ((CompositeDisposable) this.a.getValue()).clear();
        C1735270v9G c1735270v9G3 = new C1735270v9G();
        c1735270v9G3.LIZLLL = z2;
        c1735270v9G3.LIZ = enterFrom;
        String str2 = request.LIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1735270v9G3.LIZJ = str2;
        AutoEmojiFetchStatus autoEmojiFetchStatus3 = AutoEmojiFetchStatus.FETCH_LOADING;
        Intrinsics.checkNotNullParameter(autoEmojiFetchStatus3, "<set-?>");
        c1735270v9G3.LIZIZ = autoEmojiFetchStatus3;
        al1(c1735270v9G3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doRealSearch: request=");
        sb2.append(request);
        sb2.append(", isLoadMore=");
        sb2.append(z2);
        IMLog.i(StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(request.LIZ, techMonitor.LJFF.LIZ) && techMonitor.LIZIZ == 0) {
            techMonitor.LIZIZ = System.currentTimeMillis();
        }
        System.currentTimeMillis();
        boolean z3 = request.LJII;
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        String strLIZ = C19909112oI.LIZ();
        String str3 = request.LIZ;
        int i = request.LJFF;
        String str4 = request.LIZIZ;
        Boolean bool = Boolean.FALSE;
        String str5 = request.LIZJ;
        String str6 = request.LIZLLL;
        int i2 = request.LJ;
        boolean zLJJJI = PlatformAbility.LIZIZ.getProfile().LJJJI();
        boolean z4 = request.LJII;
        int i3 = request.LJI;
        String checksum = null;
        if (this.d.getValue() != null) {
            boolean z5 = AutoEmojiCacheManager.LIZIZ;
            AutoEmojiIntervene autoEmojiInterveneLIZJ = IMResourceManager.LIZ.LIZJ();
            if (autoEmojiInterveneLIZJ != null) {
                checksum = autoEmojiInterveneLIZJ.getChecksum();
            }
        }
        Observable map = chatRoomApi.searchEmoticon(strLIZ, str3, i, str4, bool, str5, str6, i2, null, zLJJJI ? 1 : 0, z4 ? 1 : 0, i3, checksum, C0FQE.LIZIZ().recommendAgeStage, C0FQE.LIZIZ().getGender()).map(new AFunctionS466S0100000_34(AFLambdaS392S0000000_34.get$arr$(52), 6));
        if (!z2 && Intrinsics.areEqual(enterFrom, "associate_emoji")) {
            map = Observable.create(new ObservableOnSubscribe() { // from class: X.0v9i
                /* JADX WARN: Removed duplicated region for block: B:19:0x00b6  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0157  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x0207  */
                @Override // io.reactivex.ObservableOnSubscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void subscribe(io.reactivex.ObservableEmitter<X.C1735380v9R> r19) {
                    /*
                        Method dump skipped, instructions count: 533
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1735550v9i.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }).flatMap(new AFunctionS466S0100000_34(new ALambdaS918S0100000_34(map, (Observable<C1735380v9R>) 203), 6));
        }
        ((CompositeDisposable) this.a.getValue()).add(map.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS466S0100000_34(new ALambdaS4S1410000_34(techMonitor, request, this, enterFrom, z2, c1735270v9G3, 0), 6)).subscribe(new AConsumerS121S0100000_34(new ALambdaS10S0220000_34(z2, c1735270v9G3, z3, this, 0), 31), new AConsumerS121S0100000_34(new ALambdaS111S0400000_34(c1735270v9G3, techMonitor, request, this, 1), 31)));
    }
}
