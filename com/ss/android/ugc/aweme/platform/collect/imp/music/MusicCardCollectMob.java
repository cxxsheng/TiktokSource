package com.ss.android.ugc.aweme.platform.collect.imp.music;

import X.C0G0A;
import X.C1028470clG;
import X.InterfaceC1074120dwt;
import X.InterfaceC1340790kt0;
import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicCardCollectMob implements InterfaceC1074120dwt<C0G0A> {
    public final Function3<EventMapBuilder, Boolean, Aweme, Unit> LIZ;
    public long LIZIZ = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public MusicCardCollectMob(Function3<? super EventMapBuilder, ? super Boolean, ? super Aweme, Unit> function3) {
        this.LIZ = function3;
    }

    @Override // X.InterfaceC1074120dwt
    public final void LIZ(CollectClient client, boolean z, InterfaceC1340790kt0 interfaceC1340790kt0) {
        C0G0A collectData = (C0G0A) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Context context = client.LJIILIIL;
        if (context != null) {
            String strLJI = client.LJI();
            String strLIZJ = client.LIZJ();
            if (z) {
                Aweme aweme = collectData.LIZ;
                this.LIZIZ = System.currentTimeMillis();
                EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(context, aweme, strLJI, strLIZJ);
                C1028470clG.LIZ(eventMapBuilderLIZIZ, aweme, "favourite_video", strLJI, true);
                Function3<EventMapBuilder, Boolean, Aweme, Unit> function3 = this.LIZ;
                if (function3 != null) {
                    function3.invoke(eventMapBuilderLIZIZ, Boolean.TRUE, aweme);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_video", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectMob", "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectMob", "collectMob", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
                return;
            }
            Aweme aweme2 = collectData.LIZ;
            long jCurrentTimeMillis = -1;
            if (this.LIZIZ != -1) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
            }
            EventMapBuilder eventMapBuilderLIZIZ2 = LIZIZ(context, aweme2, strLJI, strLIZJ);
            C1028470clG.LIZ(eventMapBuilderLIZIZ2, aweme2, "cancel_favourite_video", strLJI, true);
            eventMapBuilderLIZIZ2.appendParam("duration", String.valueOf(jCurrentTimeMillis));
            Function3<EventMapBuilder, Boolean, Aweme, Unit> function32 = this.LIZ;
            if (function32 != null) {
                Intrinsics.checkNotNull(eventMapBuilderLIZIZ2);
                function32.invoke(eventMapBuilderLIZIZ2, Boolean.FALSE, aweme2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_video", eventMapBuilderLIZIZ2.builder(), "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectMob", "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectMob", "unCollectMob", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZIZ(android.content.Context r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectMob.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }
}
