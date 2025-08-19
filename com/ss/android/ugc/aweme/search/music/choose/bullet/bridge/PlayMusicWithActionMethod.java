package com.ss.android.ugc.aweme.search.music.choose.bullet.bridge;

import X.AbstractC1506330pC0;
import X.C1181120gjT;
import X.C1216020hdl;
import X.InterfaceC537170KvI;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayMusicWithActionMethod extends AbstractC1506330pC0 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final List<Long> d;
    public final List<C1216020hdl> e;
    public final String f;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            C1216020hdl observer = (C1216020hdl) it.next();
            SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.c.getValue();
            if (searchMusicBulletPlayerHelper != null) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                searchMusicBulletPlayerHelper.a.removeObserver(observer);
            }
        }
        ((ArrayList) this.e).clear();
        ((ArrayList) this.d).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayMusicWithActionMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 297));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 298));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 299));
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = "playMusicWithAction";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("music");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("music_extra");
            String strOptString2 = params.optString("action");
            int iOptInt = params.optInt("current_time");
            if (jSONObjectOptJSONObject != null) {
                Intrinsics.checkNotNull(strOptString);
                Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0fGT
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                Music music = (Music) objFromJson;
                music.setMid(jSONObjectOptJSONObject.optString("id_str"));
                Intrinsics.checkNotNull(strOptString2);
                LIZIZ(music, strOptString2, iOptInt, jSONObjectOptJSONObject);
            } else {
                C1181120gjT.LIZLLL("BulletMusicPlayerLogS", "musicExtra is null");
            }
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.bul.br.pla90", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C1181120gjT.LIZLLL("BulletMusicPlayerLogS", message);
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r12 > 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.music.model.Music r10, java.lang.String r11, int r12, org.json.JSONObject r13) {
        /*
            r9 = this;
            kotlin.Lazy r0 = r9.c
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper r3 = (com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper) r3
            java.lang.String r2 = "BulletMusicPlayerLogS"
            if (r3 != 0) goto L12
            java.lang.String r0 = "playHelper is null!!!"
            X.C1181120gjT.LIZLLL(r2, r0)
            return
        L12:
            java.lang.String r0 = "play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            r1 = 0
            java.lang.String r4 = ""
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r10.getMid()
            if (r0 != 0) goto L24
            r0 = r4
        L24:
            boolean r0 = r3.bl1(r0)
            if (r0 != 0) goto Laa
            java.lang.String r0 = r10.getMid()
            if (r0 == 0) goto L31
            r4 = r0
        L31:
            boolean r0 = r3.cl1(r4)
            if (r0 == 0) goto L9e
            if (r12 <= 0) goto Laa
        L39:
            kotlin.Lazy r0 = r9.a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = (com.bytedance.ies.bullet.core.model.context.IContextProvider) r0
            r6 = 0
            if (r0 == 0) goto L9c
            java.lang.Object r4 = r0.provideInstance()
            android.content.Context r4 = (android.content.Context) r4
        L4a:
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La4
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto La4
            java.util.List<java.lang.Long> r2 = r9.d
            long r7 = r10.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L94
            X.0hdl r5 = new X.0hdl
            kotlin.Lazy r0 = r9.b
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = (com.bytedance.ies.bullet.core.model.context.IContextProvider) r0
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r0.provideInstance()
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
        L76:
            r5.<init>(r10, r0, r13, r6)
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<kotlin.Pair<X.0ZGP, java.lang.String>> r0 = r3.a
            r0.observe(r4, r5, r1)
            java.util.List<java.lang.Long> r2 = r9.d
            long r0 = r10.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r0)
            java.util.List<X.0hdl> r0 = r9.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r5)
        L94:
            int r0 = r12 * 1000
            r3.dl1(r4, r10, r0)
            return
        L9a:
            r0 = r6
            goto L76
        L9c:
            r4 = r6
            goto L4a
        L9e:
            if (r12 != 0) goto L39
            r3.fl1(r1)
            goto L39
        La4:
            java.lang.String r0 = "play fragmentActivity is null"
            X.C1181120gjT.LIZLLL(r2, r0)
            return
        Laa:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r10.getMid()
            r1.append(r0)
            java.lang.String r0 = " music ignore play"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZLLL(r2, r0)
            return
        Lc2:
            java.lang.String r0 = r10.getMid()
            if (r0 != 0) goto Lc9
            r0 = r4
        Lc9:
            boolean r0 = r3.cl1(r0)
            if (r0 != 0) goto Lf4
            java.lang.String r0 = r10.getMid()
            if (r0 == 0) goto Ld6
            r4 = r0
        Ld6:
            boolean r0 = r3.bl1(r4)
            if (r0 != 0) goto Lf4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r10.getMid()
            r1.append(r0)
            java.lang.String r0 = " music ignore pause"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZLLL(r2, r0)
            return
        Lf4:
            r3.fl1(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.music.choose.bullet.bridge.PlayMusicWithActionMethod.LIZIZ(com.ss.android.ugc.aweme.music.model.Music, java.lang.String, int, org.json.JSONObject):void");
    }
}
