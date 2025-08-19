package com.ss.android.ugc.aweme.search.music.choose.bullet.xbridge.idl_bridges;

import X.AbstractC1124720fGV;
import X.C0ZGP;
import X.C0ZGS;
import X.C1181120gjT;
import X.C1216020hdl;
import X.C600602Ft;
import X.InterfaceC1124710fGU;
import X.InterfaceC1124770fGa;
import X.RunnableC1124740fGX;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.music.MusicEventLogger;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.search.music.choose.bullet.xbridge.idl_bridges.XPlayMusicWithActionMethod;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class XPlayMusicWithActionMethod extends AbstractC1124720fGV implements WeakHandler.IHandler {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 304));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 306));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 305));
    public final WeakHandler g;
    public RunnableC1124740fGX h;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public XPlayMusicWithActionMethod() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "XPlayMusicWithActionMethod_<init>_weakHandler");
        this.g = weakHandler;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        RunnableC1124740fGX runnableC1124740fGX = this.h;
        if (runnableC1124740fGX != null) {
            QmiHandler.removeCallbacks2(this.g, runnableC1124740fGX);
        }
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.e.getValue();
        if (searchMusicBulletPlayerHelper != null) {
            searchMusicBulletPlayerHelper.el1();
        }
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper2 = (SearchMusicBulletPlayerHelper) this.e.getValue();
        if (searchMusicBulletPlayerHelper2 != null) {
            searchMusicBulletPlayerHelper2.l = null;
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        int iIntValue;
        Object objCreateFailure;
        String string;
        InterfaceC1124710fGU params = (InterfaceC1124710fGU) xBaseParamModel;
        String str = "";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.e.getValue();
            if (searchMusicBulletPlayerHelper != null) {
                searchMusicBulletPlayerHelper.l = null;
            }
            String strOptString = params.toJSON().optString("music");
            Map<String, Object> music_extra = params.getMusic_extra();
            final Map<String, Object> log_extra = params.getLog_extra();
            String action = params.getAction();
            Number current_time = params.getCurrent_time();
            if (current_time != null) {
                iIntValue = current_time.intValue();
            } else {
                iIntValue = 0;
            }
            if (music_extra != null) {
                try {
                    objCreateFailure = new JSONObject(music_extra);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.mu.cho1.bul.xb.id.xpl9", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                JSONObject jSONObject = new JSONObject();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = jSONObject;
                }
                final JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                Intrinsics.checkNotNull(strOptString);
                Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0fGZ
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                final Music music = (Music) objFromJson;
                Object objLIZ = C600602Ft.LIZ(music_extra, "id_str");
                if (objLIZ == null || (string = objLIZ.toString()) == null) {
                    string = "";
                }
                music.setMid(string);
                LIZJ(music, action, iIntValue, jSONObject2, log_extra);
                SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper2 = (SearchMusicBulletPlayerHelper) this.e.getValue();
                if (searchMusicBulletPlayerHelper2 != null) {
                    searchMusicBulletPlayerHelper2.l = new C0ZGS() { // from class: X.0fGW
                        public long LIZ;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v1, types: [X.0fGX, java.lang.Runnable] */
                        @Override // X.C0ZGS
                        public final void LIZ(final long j, String mid) {
                            Intrinsics.checkNotNullParameter(mid, "mid");
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            long millis = timeUnit.toMillis(music.getDuration()) - j;
                            if (this.h == null && millis < timeUnit.toMillis(1L)) {
                                final XPlayMusicWithActionMethod xPlayMusicWithActionMethod = this;
                                final Music music2 = music;
                                final JSONObject jSONObject3 = jSONObject2;
                                final Map<String, Object> map = log_extra;
                                ?? r6 = new Runnable() { // from class: X.0fGX
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        XPlayMusicWithActionMethod xPlayMusicWithActionMethod2 = xPlayMusicWithActionMethod;
                                        xPlayMusicWithActionMethod2.h = null;
                                        xPlayMusicWithActionMethod2.LIZJ(music2, "play", 0, jSONObject3, map);
                                    }
                                };
                                xPlayMusicWithActionMethod.h = r6;
                                xPlayMusicWithActionMethod.g.postDelayed(r6, millis);
                            }
                            IBulletContainer iBulletContainer = (IBulletContainer) this.f.getValue();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (iBulletContainer != null && jElapsedRealtime - this.LIZ >= 450) {
                                final JSONObject jSONObject4 = jSONObject2;
                                IEvent iEvent = new IEvent(jSONObject4, j) { // from class: X.0fGY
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
                                        JSONObject jSONObject5 = new JSONObject();
                                        jSONObject5.put("music_extra", jSONObject4);
                                        jSONObject5.put("playback_time", Float.valueOf(j / 1000.0f));
                                        this.LIZ = jSONObject5;
                                    }
                                };
                                this.LIZ = jElapsedRealtime;
                                iBulletContainer.onEvent(iEvent);
                            }
                        }
                    };
                }
            } else {
                C1181120gjT.LIZLLL("BulletMusicPlayerLogSX", "musicExtra is null");
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1124770fGa.class), null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.bul.xb.id.xpl9", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String message2 = e.getMessage();
            if (message2 != null) {
                str = message2;
            }
            C1181120gjT.LIZLLL("BulletMusicPlayerLogSX", str);
        }
    }

    public final void LIZJ(Music music, String str, int i, JSONObject musicExtra, Map<String, ? extends Object> map) {
        FragmentActivity fragmentActivity;
        Pair<C0ZGP, String> value;
        C0ZGP first;
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.e.getValue();
        if (searchMusicBulletPlayerHelper == null) {
            C1181120gjT.LIZLLL("BulletMusicPlayerLogSX", "playHelper is null!!!");
            return;
        }
        if (Intrinsics.areEqual(str, "play")) {
            if (i == 0 && ((value = searchMusicBulletPlayerHelper.a.getValue()) == null || (first = value.getFirst()) == null || first.LIZ != 0)) {
                searchMusicBulletPlayerHelper.fl1(0);
            }
            Context context = (Context) this.d.getValue();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                MusicEventLogger musicEventLogger = new MusicEventLogger(music, TypeIntrinsics.asMutableMap(map));
                musicEventLogger.LIZ();
                C1216020hdl c1216020hdl = new C1216020hdl(music, (IBulletContainer) this.f.getValue(), musicExtra, musicEventLogger);
                long id = music.getId();
                searchMusicBulletPlayerHelper.el1();
                searchMusicBulletPlayerHelper.a.observe(fragmentActivity, c1216020hdl, false);
                searchMusicBulletPlayerHelper.n.append(id, c1216020hdl);
                Intrinsics.checkNotNullParameter(musicExtra, "musicExtra");
                searchMusicBulletPlayerHelper.k = musicExtra;
                searchMusicBulletPlayerHelper.dl1(fragmentActivity, music, i * 1000);
                return;
            }
            C1181120gjT.LIZLLL("BulletMusicPlayerLogSX", "play fragmentActivity is null");
            return;
        }
        String mid = music.getMid();
        String str2 = "";
        if (mid == null) {
            mid = "";
        }
        if (!searchMusicBulletPlayerHelper.cl1(mid)) {
            String mid2 = music.getMid();
            if (mid2 != null) {
                str2 = mid2;
            }
            if (!searchMusicBulletPlayerHelper.bl1(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(music.getMid());
                sb.append(" music ignore pause");
                C1181120gjT.LIZLLL("BulletMusicPlayerLogSX", StringBuilderCache.release(sb));
                return;
            }
        }
        searchMusicBulletPlayerHelper.fl1(0);
    }
}
