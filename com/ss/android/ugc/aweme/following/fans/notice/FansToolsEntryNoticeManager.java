package com.ss.android.ugc.aweme.following.fans.notice;

import X.C429301ey;
import X.InterfaceC1299760jop;
import Y.AFunctionS461S0100000_28;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.following.fans.FansToolsNoticeEntry;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FansToolsEntryNoticeManager implements InterfaceC1299760jop {
    public final FansToolsNoticeEntry LIZ;
    public final InterfaceC1299760jop LIZIZ;
    public FansToolsNoticeType LIZJ;
    public final BehaviorSubject<FansToolsNoticeType> LIZLLL;
    public final Observable<Boolean> LJ;

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fans_tools_click_");
        sb.append(this.LIZ.getKevaKey());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1299760jop
    public final void LIZ(FansToolsNoticeEntry source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ.getKevaKey());
        sb.append("] notify(");
        sb.append(source.getKevaKey());
        sb.append(") dismiss");
        CrashlyticsWrapper.log(4, "FansToolsNoticeEntryManger", StringBuilderCache.release(sb));
        if (this.LIZ == source) {
            return;
        }
        Keva keva = C429301ey.LIZ;
        C429301ey.LIZJ(Long.valueOf(System.currentTimeMillis()), LIZIZ(), true);
        if (this.LIZJ == FansToolsNoticeType.FlowUpdate) {
            LIZJ(FansToolsNoticeType.NoNotice, false);
        }
    }

    public FansToolsEntryNoticeManager(FansToolsNoticeEntry entry, InterfaceC1299760jop fansToolsEntryListener) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fansToolsEntryListener, "fansToolsEntryListener");
        this.LIZ = entry;
        this.LIZIZ = fansToolsEntryListener;
        FansToolsNoticeType fansToolsNoticeType = FansToolsNoticeType.NoNotice;
        this.LIZJ = fansToolsNoticeType;
        BehaviorSubject<FansToolsNoticeType> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(fansToolsNoticeType);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault;
        Observable map = behaviorSubjectCreateDefault.map(new AFunctionS461S0100000_28(AFLambdaS377S0000000_19.get$arr$(347), 4));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.LJ = map;
    }

    public final void LIZJ(FansToolsNoticeType fansToolsNoticeType, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice update from ");
        sb.append(this.LIZJ);
        sb.append(" to ");
        sb.append(fansToolsNoticeType);
        CrashlyticsWrapper.log(4, "FansToolsNoticeEntryManger", StringBuilderCache.release(sb));
        if (fansToolsNoticeType == FansToolsNoticeType.NoNotice && this.LIZJ == FansToolsNoticeType.FlowUpdate && z) {
            this.LIZIZ.LIZ(this.LIZ);
        }
        this.LIZJ = fansToolsNoticeType;
        this.LIZLLL.onNext(fansToolsNoticeType);
    }
}
