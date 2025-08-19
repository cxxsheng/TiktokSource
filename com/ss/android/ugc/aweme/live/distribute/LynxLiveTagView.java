package com.ss.android.ugc.aweme.live.distribute;

import X.C1EWD;
import X.C915890Zpg;
import X.C941410aUq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;

/* loaded from: classes16.dex */
public final class LynxLiveTagView extends LynxUI<View> {
    public C941410aUq a;
    public boolean b;

    public final void LIZIZ() {
        this.b = false;
        C941410aUq c941410aUq = this.a;
        if (c941410aUq != null) {
            c941410aUq.getView();
            ViewExtensionsKt.LJIIIZ(c941410aUq);
        }
        this.a = null;
    }

    public final void LIZ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C941410aUq c941410aUq = this.a;
        if (c941410aUq != null) {
            c941410aUq.getView();
            ViewExtensionsKt.LJIIIZ(c941410aUq);
            View view = getView();
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            }
            View view2 = getView();
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                viewGroup.addView(c941410aUq);
            }
        }
    }

    public LynxLiveTagView(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @LynxUIMethod
    public final void showTagByScene(ReadableMap readableMap, Callback callback) {
        int i;
        Context context;
        LIZIZ();
        if (readableMap != null) {
            i = readableMap.getInt("tag_scene", -1);
            if (i != -1) {
                LynxContext lynxContext = getLynxContext();
                C941410aUq c941410aUq = null;
                if (lynxContext != null && lynxContext.getContext() != null) {
                    int i2 = 1;
                    if (readableMap != null) {
                        i2 = readableMap.getInt("size", 1);
                    }
                    LynxContext lynxContext2 = getLynxContext();
                    if (lynxContext2 != null && (context = lynxContext2.getContext()) != null) {
                        c941410aUq = new C941410aUq(context, i2);
                    }
                    this.a = c941410aUq;
                    if (c941410aUq != null) {
                        c941410aUq.updateTagByScene(i);
                    }
                    LIZ();
                    return;
                }
            }
        } else {
            i = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTagByScene fail, params is ");
        sb.append(readableMap);
        sb.append(", tag_scene is ");
        sb.append(i);
        sb.append(", context is ");
        sb.append(getLynxContext().getContext());
        C1EWD.LIZJ(4, "LynxLiveTagView", StringBuilderCache.release(sb));
    }

    @LynxUIMethod
    public final void updatePaidStatus(ReadableMap readableMap, Callback callback) {
        boolean z = false;
        if (readableMap != null) {
            z = readableMap.getBoolean("need_reset", false);
        }
        boolean z2 = true;
        if (readableMap != null) {
            z2 = readableMap.getBoolean("has_right", true);
        }
        long j = -1;
        if (readableMap != null) {
            j = readableMap.getLong("count_down", -1L);
        }
        if (!z2 && this.b && j <= 0) {
            C941410aUq c941410aUq = this.a;
            if (c941410aUq != null) {
                c941410aUq.getView();
                C915890Zpg.LIZLLL(c941410aUq);
                return;
            }
            return;
        }
        C941410aUq c941410aUq2 = this.a;
        if (c941410aUq2 != null) {
            c941410aUq2.getView();
            C915890Zpg.LJFF(c941410aUq2);
        }
        C941410aUq c941410aUq3 = this.a;
        if (c941410aUq3 == null) {
            return;
        }
        c941410aUq3.updatePaidStatus(z, z2, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:16:0x0038, B:18:0x0046, B:20:0x004c, B:22:0x0054, B:24:0x005a, B:25:0x005f, B:28:0x0066, B:29:0x006c), top: B:34:0x0038 }] */
    @com.lynx.tasm.behavior.LynxUIMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showLiveTag(com.lynx.react.bridge.ReadableMap r9, com.lynx.react.bridge.Callback r10) {
        /*
            r8 = this;
            r8.LIZIZ()
            com.lynx.tasm.behavior.LynxContext r0 = r8.getLynxContext()
            r6 = 0
            if (r0 == 0) goto L33
            android.content.Context r0 = r0.getContext()
        Le:
            java.lang.String r5 = "LynxLiveTagView"
            if (r0 != 0) goto L18
            r1 = 4
            java.lang.String r0 = "showLiveTag fail: context is null"
            X.C1EWD.LIZJ(r1, r5, r0)
        L18:
            r7 = 1
            if (r9 == 0) goto L35
            java.lang.String r0 = "size"
            int r4 = r9.getInt(r0, r7)
            java.lang.String r1 = "room_data"
            java.lang.String r0 = ""
            java.lang.String r3 = r9.getString(r1, r0)
            r1 = 0
            if (r9 == 0) goto L37
            java.lang.String r0 = "enable_paid_tag"
            boolean r2 = r9.getBoolean(r0, r1)
            goto L38
        L33:
            r0 = r6
            goto Le
        L35:
            r4 = 1
            r3 = r6
        L37:
            r2 = 0
        L38:
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L70
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            java.lang.Object r1 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L70
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1     // Catch: java.lang.Exception -> L70
            if (r2 == 0) goto L62
            boolean r0 = r1.isPaidRoom()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L62
        L4c:
            r8.b = r7     // Catch: java.lang.Exception -> L70
            com.lynx.tasm.behavior.LynxContext r0 = r8.getLynxContext()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L5f
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L5f
            X.0aUq r6 = new X.0aUq     // Catch: java.lang.Exception -> L70
            r6.<init>(r0, r4)     // Catch: java.lang.Exception -> L70
        L5f:
            r8.a = r6     // Catch: java.lang.Exception -> L70
            goto L64
        L62:
            r7 = 0
            goto L4c
        L64:
            if (r6 == 0) goto L6c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L70
            r6.updateLiveTag(r1, r2)     // Catch: java.lang.Exception -> L70
        L6c:
            r8.LIZ()     // Catch: java.lang.Exception -> L70
            return
        L70:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.l.dis20.lyn62"
            java.lang.String r2 = "slivtag"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "showLiveTag: parse room data error "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            r0 = 6
            X.C1EWD.LIZJ(r0, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.distribute.LynxLiveTagView.showLiveTag(com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[Catch: Exception -> 0x0074, TryCatch #0 {Exception -> 0x0074, blocks: (B:16:0x0038, B:18:0x0046, B:20:0x004a, B:22:0x0050, B:24:0x0058, B:26:0x005e, B:27:0x0063, B:30:0x006a, B:31:0x0070), top: B:36:0x0038 }] */
    @com.lynx.tasm.behavior.LynxUIMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showReplayTag(com.lynx.react.bridge.ReadableMap r9, com.lynx.react.bridge.Callback r10) {
        /*
            r8 = this;
            r8.LIZIZ()
            com.lynx.tasm.behavior.LynxContext r0 = r8.getLynxContext()
            r6 = 0
            if (r0 == 0) goto L33
            android.content.Context r0 = r0.getContext()
        Le:
            java.lang.String r5 = "LynxLiveTagView"
            if (r0 != 0) goto L18
            r1 = 4
            java.lang.String r0 = "showReplayTag fail: context is null"
            X.C1EWD.LIZJ(r1, r5, r0)
        L18:
            r7 = 1
            if (r9 == 0) goto L35
            java.lang.String r0 = "size"
            int r4 = r9.getInt(r0, r7)
            java.lang.String r1 = "replay_data"
            java.lang.String r0 = ""
            java.lang.String r3 = r9.getString(r1, r0)
            r1 = 0
            if (r9 == 0) goto L37
            java.lang.String r0 = "enable_paid_tag"
            boolean r2 = r9.getBoolean(r0, r1)
            goto L38
        L33:
            r0 = r6
            goto Le
        L35:
            r4 = 1
            r3 = r6
        L37:
            r2 = 0
        L38:
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L74
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.live.vs.Episode> r0 = com.ss.android.ugc.aweme.feed.model.live.vs.Episode.class
            java.lang.Object r1 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L74
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r1 = (com.ss.android.ugc.aweme.feed.model.live.vs.Episode) r1     // Catch: java.lang.Exception -> L74
            if (r2 == 0) goto L66
            com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo r0 = r1.replayPaidInfo     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L66
            boolean r0 = r0.isPaidEpisode()     // Catch: java.lang.Exception -> L74
            if (r0 != r7) goto L66
        L50:
            r8.b = r7     // Catch: java.lang.Exception -> L74
            com.lynx.tasm.behavior.LynxContext r0 = r8.getLynxContext()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L63
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L63
            X.0aUq r6 = new X.0aUq     // Catch: java.lang.Exception -> L74
            r6.<init>(r0, r4)     // Catch: java.lang.Exception -> L74
        L63:
            r8.a = r6     // Catch: java.lang.Exception -> L74
            goto L68
        L66:
            r7 = 0
            goto L50
        L68:
            if (r6 == 0) goto L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L74
            r6.updateReplayTag(r1, r2)     // Catch: java.lang.Exception -> L74
        L70:
            r8.LIZ()     // Catch: java.lang.Exception -> L74
            return
        L74:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.l.dis20.lyn62"
            java.lang.String r2 = "srep4tag"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "showLiveTag: parse replay data error "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            r0 = 6
            X.C1EWD.LIZJ(r0, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.distribute.LynxLiveTagView.showReplayTag(com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
    }
}
