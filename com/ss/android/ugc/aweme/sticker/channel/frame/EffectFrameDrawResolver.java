package com.ss.android.ugc.aweme.sticker.channel.frame;

import X.AbstractC533090Koi;
import X.C1DRD;
import X.C1G59;
import X.C418520GMl;
import X.C739390Ssg;
import X.InterfaceC428000Gjb;
import X.InterfaceC690560Qw7;
import Y.ACListenerS12S1201000_16;
import Y.AObjectS286S0100000_16;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class EffectFrameDrawResolver extends AbstractC533090Koi {
    public final ShortVideoContext b;
    public final Context c;
    public final LifecycleOwner d;
    public InterfaceC428000Gjb e;
    public final Keva f;

    public final void LIZLLL(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interface", "privacy");
        jSONObject.put("permission", i);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectFrameDrawResolver(InterfaceC690560Qw7 cameraApiComponent, ShortVideoContext shortVideoContext, AppCompatActivity context, LifecycleOwner lifecycleOwner) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.b = shortVideoContext;
        this.c = context;
        this.d = lifecycleOwner;
        cameraApiComponent.O21().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 336));
        this.f = Keva.getRepo("camera_record_tc_effect");
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, final int i, JSONObject requestJsonObject, final Effect effect) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (TextUtils.equals("privacy", interfaceName)) {
            final String strOptString = requestJsonObject.optString("sticker_id", "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() <= 0 && (effect == null || (strOptString = effect.getEffectId()) == null || strOptString.length() <= 0)) {
                strOptString = "";
            }
            if (strOptString.length() > 0) {
                Keva keva = this.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sticker_privacy_dialog_");
                sb.append(strOptString);
                z = keva.getBoolean(StringBuilderCache.release(sb), false);
            } else {
                z = this.f.getBoolean("privacy_dialog", false);
            }
            final String strOptString2 = requestJsonObject.optString("dialog_text", "");
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EffectFrameDrawResolver::hasShownBefore=");
            sb2.append(z);
            sb2.append(" stickerId=");
            sb2.append(strOptString);
            C1G59.LIZLLL(c418520GMl, "BaseEffectHandler", StringBuilderCache.release(sb2));
            if (!z) {
                ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.sticker.channel.frame.EffectFrameDrawResolver$handleEffectMessage$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        C1DRD c1drd = new C1DRD();
                        String str = strOptString2;
                        EffectFrameDrawResolver effectFrameDrawResolver = this.this$0;
                        int i2 = i;
                        String str2 = strOptString;
                        Effect effect2 = effect;
                        Intrinsics.checkNotNull(str);
                        if (str.length() > 0) {
                            c1drd.LIZ.LIZ = str;
                        } else {
                            c1drd.LIZ.LIZ = C739390Ssg.LIZJ(R.string.__res_0x7f112a7b);
                        }
                        c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f112a79), new ACListenerS12S1201000_16(effectFrameDrawResolver, i2, str2, effect2, 0));
                        c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f112a7a), new ACListenerS12S1201000_16(effectFrameDrawResolver, i2, str2, effect2, 1));
                        EffectFrameDrawResolver effectFrameDrawResolver2 = this.this$0;
                        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(effectFrameDrawResolver2.c, 1411, c1drd);
                        interfaceC428000GjbLIZ.show();
                        effectFrameDrawResolver2.e = interfaceC428000GjbLIZ;
                        return Unit.INSTANCE;
                    }
                });
            } else {
                LIZLLL(0, i);
            }
        }
    }
}
