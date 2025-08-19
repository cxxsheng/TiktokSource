package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.C1216210he4;
import X.C1216340heH;
import X.InterfaceC1216280heB;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.SearchMusicActionBridge;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchMusicActionBridge extends AbstractC1506330pC0 {
    public final String a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public JSONObject g;
    public final C1216210he4 h;
    public final List<Long> i;
    public final List<C1216340heH> j;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        ((ArrayList) this.i).clear();
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            C1216340heH c1216340heH = (C1216340heH) it.next();
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.d.getValue();
            if (musicPlayHelper != null) {
                musicPlayHelper.rl1(c1216340heH);
            }
        }
        super.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0he4] */
    public SearchMusicActionBridge(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "searchMusicAction";
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, BalanceExecutionNormalLow.ID));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 161));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 203));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 204));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 205));
        this.h = new InterfaceC1216280heB() { // from class: X.0he4
            @Override // X.InterfaceC1216280heB
            public final void LIZ(final double d, String musicId) {
                IBulletContainer iBulletContainer;
                Intrinsics.checkNotNullParameter(musicId, "musicId");
                IContextProvider iContextProvider = (IContextProvider) this.LIZ.c.getValue();
                if (iContextProvider != null && (iBulletContainer = (IBulletContainer) iContextProvider.provideInstance()) != null) {
                    final SearchMusicActionBridge searchMusicActionBridge = this.LIZ;
                    iBulletContainer.onEvent(new IEvent(searchMusicActionBridge, d) { // from class: X.0he5
                        public final JSONObject LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "musicPlaybackTime";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("music_extra", searchMusicActionBridge.g);
                            jSONObject.put("playback_time", d);
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        };
        this.i = new ArrayList();
        this.j = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ec, code lost:
    
        if (r7 == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ee, code lost:
    
        r7 = r7.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f4, code lost:
    
        if (r7 == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f6, code lost:
    
        r7 = r7.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f8, code lost:
    
        r7 = r8.Zk1(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01fc, code lost:
    
        if (r7 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01fe, code lost:
    
        r7 = r7.tabType;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0204, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7, r6) == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0206, code lost:
    
        r8 = (com.ss.android.ugc.aweme.discover.model.SearchStateViewModel) r28.e.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020e, code lost:
    
        if (r8 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0210, code lost:
    
        r8 = r8.searchState;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0212, code lost:
    
        if (r8 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0214, code lost:
    
        r8 = r8.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x021a, code lost:
    
        if (r8 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0221, code lost:
    
        if (r8.intValue() != 3) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0223, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("ignore play curTab is ");
        r1.append(r7);
        r1.append(" playTab is ");
        r1.append(r6);
        r1.append(" searchState = ");
        r0 = (com.ss.android.ugc.aweme.discover.model.SearchStateViewModel) r28.e.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0246, code lost:
    
        if (r0 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0248, code lost:
    
        r0 = r0.searchState;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024a, code lost:
    
        if (r0 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x024c, code lost:
    
        r3 = r0.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0252, code lost:
    
        r1.append(r3);
        X.C1181120gjT.LIZLLL("PlayMusicBridge", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x025d, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x025f, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0261, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0262, code lost:
    
        com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper.pl1(r0, r1, r2, r4, new X.C1216400heN(0, r13, r5, r15, r16, "full_song_player", r13, (java.lang.String) null, (org.json.JSONObject) null, 896));
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0285, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0286, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.d.ui.sea.j.bul.sea243", "h", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r30.onFailed(0, r4.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0299, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bb, code lost:
    
        if (r6 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c1, code lost:
    
        if (r15 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c3, code lost:
    
        r15 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c4, code lost:
    
        if (r6 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c6, code lost:
    
        r16 = r6.optString("search_result_id", "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ca, code lost:
    
        if (r16 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01cc, code lost:
    
        r16 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ce, code lost:
    
        if (r6 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d0, code lost:
    
        r6 = r6.optString("music_play_tab");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d6, code lost:
    
        if (r6 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d8, code lost:
    
        r6 = "music";
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01da, code lost:
    
        r8 = X.C1163990gHq.LIZ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01de, code lost:
    
        r7 = (com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel) r28.f.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e6, code lost:
    
        if (r7 == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e8, code lost:
    
        r7 = r7.Zk1();
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0124 A[PHI: r3 r19
      0x0124: PHI (r3v35 boolean) = (r3v31 boolean), (r3v36 boolean) binds: [B:49:0x0122, B:47:0x011c] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r19v5 java.lang.String) = (r19v1 java.lang.String), (r19v6 java.lang.String) binds: [B:49:0x0122, B:47:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0128 A[Catch: all -> 0x027f, PHI: r3 r19 r21
      0x0128: PHI (r3v34 boolean) = (r3v31 boolean), (r3v35 boolean) binds: [B:49:0x0122, B:51:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r19v4 java.lang.String) = (r19v1 java.lang.String), (r19v5 java.lang.String) binds: [B:49:0x0122, B:51:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r21v4 java.lang.String) = (r21v1 java.lang.String), (r21v5 java.lang.String) binds: [B:49:0x0122, B:51:0x0126] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x027f, blocks: (B:28:0x00d7, B:30:0x00df, B:32:0x00ec, B:34:0x00f4, B:36:0x00fa, B:37:0x00fe, B:42:0x010d, B:52:0x0128, B:55:0x0130, B:48:0x011e, B:56:0x0148, B:58:0x0161, B:60:0x0165, B:62:0x016d, B:64:0x0173, B:65:0x0177, B:67:0x0181, B:69:0x0189, B:71:0x0191, B:73:0x0199, B:75:0x01a1, B:79:0x01ac, B:89:0x01c6, B:93:0x01d0, B:96:0x01da, B:85:0x01bd), top: B:141:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012e A[PHI: r3 r19 r21
      0x012e: PHI (r3v32 boolean) = (r3v34 boolean), (r3v35 boolean) binds: [B:53:0x012c, B:51:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r19v2 java.lang.String) = (r19v4 java.lang.String), (r19v5 java.lang.String) binds: [B:53:0x012c, B:51:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r21v2 java.lang.String) = (r21v4 java.lang.String), (r21v5 java.lang.String) binds: [B:53:0x012c, B:51:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r29, final X.InterfaceC537170KvI r30) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.SearchMusicActionBridge.handle(org.json.JSONObject, X.0KvI):void");
    }
}
