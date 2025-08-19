package com.ss.android.ugc.aweme.feed.mensa.utils;

import X.C19RT;
import X.C19TM;
import X.C19TO;
import X.C19TW;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedDescLayoutEventListener implements C19TW {
    public final MensaContext LIZ;
    public Pair<String, Boolean> LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public Rect LJII;
    public final Lazy LJIIIIZZ;
    public final C19TO LJIIIZ;

    public final void LIZ() {
        this.LJII = null;
        if (!this.LJ) {
            return;
        }
        this.LJ = false;
        C19TO c19to = this.LJIIIZ;
        MensaContext mensaContext = this.LIZ;
        c19to.getClass();
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Iterator it = ((ArrayList) c19to.LIZ).iterator();
        while (it.hasNext()) {
            ((C19TM) it.next()).LIZ(mensaContext);
        }
    }

    public FeedDescLayoutEventListener(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        this.LIZ = mensaContext;
        this.LJIIIIZZ = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 334));
        C19TO c19to = new C19TO();
        ((ArrayList) c19to.LIZ).add(new C19TM() { // from class: X.19SV
            public boolean LIZ;

            @Override // X.C19TM
            public final void LIZ(MensaContext mensaContext2) {
                String eventType;
                Intrinsics.checkNotNullParameter(mensaContext2, "mensaContext");
                if (this.LIZ) {
                    this.LIZ = false;
                    Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext2);
                    VideoItemParams videoItemParams = mensaContext2.getMParams().LIZJ;
                    if (videoItemParams != null) {
                        eventType = videoItemParams.getEventType();
                    } else {
                        eventType = null;
                    }
                    if (DetailPagePanelProxy.LIZJ(awemeLIZIZ, eventType)) {
                        DetailPagePanelDataPreloader.LIZ(mensaContext2.getMParams().LIZJ);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
            @Override // X.C19TM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "mensaContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C19RT.LIZIZ(r7)
                    com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r7.getMParams()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LIZJ
                    if (r0 == 0) goto L7c
                    java.lang.String r0 = r0.getEventType()
                L15:
                    boolean r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy.LIZJ(r1, r0)
                    r4 = 0
                    java.lang.String r3 = ""
                    if (r0 != 0) goto L50
                    java.lang.String r5 = "aweme not valid for related recommend"
                    r1 = 0
                L21:
                    r4 = r1
                    if (r4 == 0) goto L33
                    androidx.fragment.app.FragmentActivity r2 = X.C19RT.LIZ(r7)
                    com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r7.getMParams()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r0.LIZJ
                    com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader$PreloadSource r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader.PreloadSource.ON_TOGGLE_DOWN
                    com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader.LIZJ(r0, r2, r1)
                L33:
                    r6.LIZ = r4
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "preloadFlow: "
                    r1.append(r0)
                    r1.append(r4)
                    r0 = 32
                    r1.append(r0)
                    if (r4 != 0) goto L49
                    r3 = r5
                L49:
                    r1.append(r3)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    return r4
                L50:
                    r1 = 1
                    r5 = r3
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r7)
                    if (r0 == 0) goto L21
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L21
                    int r2 = r0.getDuration()
                    r0 = 30000(0x7530, float:4.2039E-41)
                    if (r2 < r0) goto L21
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "duration: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = " over SingleColumnAOD2Duration 30000"
                    r1.append(r0)
                    java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    goto L33
                L7c:
                    r0 = 0
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19SV.LIZIZ(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext):boolean");
            }

            @Override // X.C19TM
            public final boolean LIZJ(MotionEvent event, MensaContext mensaContext2, boolean z) {
                String eventType;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(mensaContext2, "mensaContext");
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext2);
                VideoItemParams videoItemParams = mensaContext2.getMParams().LIZJ;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                if (!DetailPagePanelProxy.LIZJ(awemeLIZIZ, eventType) || !mensaContext2.getMParams().LJIJJLI) {
                    return false;
                }
                return z;
            }
        });
        ((ArrayList) c19to.LIZ).add(new C19TM() { // from class: X.19SW
            public boolean LIZ;

            @Override // X.C19TM
            public final void LIZ(MensaContext mensaContext2) {
                Intrinsics.checkNotNullParameter(mensaContext2, "mensaContext");
                if (this.LIZ) {
                    this.LIZ = false;
                    C1229360hzH.LIZ(C19RT.LIZ(mensaContext2), false);
                }
            }

            @Override // X.C19TM
            public final boolean LIZIZ(MensaContext mensaContext2) {
                String eventType;
                Intrinsics.checkNotNullParameter(mensaContext2, "mensaContext");
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext2);
                VideoItemParams videoItemParams = mensaContext2.getMParams().LIZJ;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                boolean zLIZJ = DetailPagePanelProxy.LIZJ(awemeLIZIZ, eventType);
                if (zLIZJ) {
                    C1229360hzH.LIZLLL(C19RT.LIZ(mensaContext2), "pod");
                }
                this.LIZ = zLIZJ;
                return zLIZJ;
            }

            @Override // X.C19TM
            public final boolean LIZJ(MotionEvent event, MensaContext mensaContext2, boolean z) {
                String eventType;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(mensaContext2, "mensaContext");
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext2);
                VideoItemParams videoItemParams = mensaContext2.getMParams().LIZJ;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                if (!DetailPagePanelProxy.LIZJ(awemeLIZIZ, eventType)) {
                    return false;
                }
                return true;
            }
        });
        this.LJIIIZ = c19to;
    }

    @Override // X.C19TW
    public void onTouchEvent(MotionEvent motionEvent) {
        String aid;
        if (motionEvent == null) {
            return;
        }
        Aweme awemeLIZIZ = C19RT.LIZIZ(this.LIZ);
        String eventType = null;
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        Pair<String, Boolean> pair = this.LIZIZ;
        if (pair == null) {
            pair = TuplesKt.to(aid, null);
        }
        if (!Intrinsics.areEqual(pair.getFirst(), aid)) {
            pair = TuplesKt.to(pair.getFirst(), null);
        }
        if (pair.getSecond() != null) {
            Boolean second = pair.getSecond();
            if (second == null || !second.booleanValue()) {
                return;
            }
        } else {
            Aweme awemeLIZIZ2 = C19RT.LIZIZ(this.LIZ);
            VideoItemParams videoItemParams = this.LIZ.getMParams().LIZJ;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            if (DetailPagePanelProxy.LIZJ(awemeLIZIZ2, eventType)) {
                this.LIZIZ = TuplesKt.to(aid, Boolean.TRUE);
            } else {
                this.LIZIZ = TuplesKt.to(aid, Boolean.FALSE);
                return;
            }
        }
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, motionEvent, 45);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2) {
                if (action == 3) {
                    if (!this.LJFF) {
                        LIZ();
                    }
                    this.LJFF = true;
                    return;
                }
                return;
            }
            if (this.LJFF) {
                return;
            }
            if (Math.abs(motionEvent.getX() - this.LIZJ) <= ((Number) this.LJIIIIZZ.getValue()).intValue() && Math.abs(motionEvent.getY() - this.LIZLLL) <= ((Number) this.LJIIIIZZ.getValue()).intValue()) {
                return;
            }
            LIZ();
            this.LJFF = true;
            return;
        }
        this.LIZJ = motionEvent.getX();
        this.LIZLLL = motionEvent.getY();
        aLambdaS569S0200000_44.invoke();
    }
}
