package com.ss.android.ugc.aweme.miniluna.api;

import X.C2376871HuM;
import X.C603502Gw;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class LunaHeaderInterceptor implements Interceptor {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OutputDeviceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OutputDeviceType[] $VALUES;
        public static final OutputDeviceType BLUETOOTH;
        public static final OutputDeviceType PHONE_DEVICE;
        public static final OutputDeviceType UNKNOWN_DEVICE;
        public static final OutputDeviceType WIRED_HEADSET;
        public final String type;

        public static EnumEntries<OutputDeviceType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static OutputDeviceType[] values() {
            return (OutputDeviceType[]) $VALUES.clone();
        }

        static {
            OutputDeviceType outputDeviceType = new OutputDeviceType("BLUETOOTH", 0, "Bluetooth");
            BLUETOOTH = outputDeviceType;
            OutputDeviceType outputDeviceType2 = new OutputDeviceType("PHONE_DEVICE", 1, "Phone");
            PHONE_DEVICE = outputDeviceType2;
            OutputDeviceType outputDeviceType3 = new OutputDeviceType("WIRED_HEADSET", 2, "WiredHeadset");
            WIRED_HEADSET = outputDeviceType3;
            OutputDeviceType outputDeviceType4 = new OutputDeviceType("UNKNOWN_DEVICE", 3, "UnknownDevice");
            UNKNOWN_DEVICE = outputDeviceType4;
            OutputDeviceType[] outputDeviceTypeArr = {outputDeviceType, outputDeviceType2, outputDeviceType3, outputDeviceType4};
            $VALUES = outputDeviceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(outputDeviceTypeArr);
        }

        public static OutputDeviceType valueOf(String str) {
            return (OutputDeviceType) Enum.valueOf(OutputDeviceType.class, str);
        }

        public OutputDeviceType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public static String LIZ(String str) {
        OutputDeviceType outputDeviceType;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int soundOutputDevice = AudioUtils.getSoundOutputDevice(appContextManager.getApplicationContext());
        if (soundOutputDevice != 0) {
            if (soundOutputDevice != 1) {
                if (soundOutputDevice != 2) {
                    outputDeviceType = OutputDeviceType.UNKNOWN_DEVICE;
                } else {
                    outputDeviceType = OutputDeviceType.BLUETOOTH;
                }
            } else {
                outputDeviceType = OutputDeviceType.WIRED_HEADSET;
            }
        } else {
            outputDeviceType = OutputDeviceType.PHONE_DEVICE;
        }
        arrayList.add(new C2376871HuM("output_device_type", outputDeviceType.getType()));
        arrayList.add(new C2376871HuM("channel", appContextManager.getChannel()));
        StringBuilder sb = new StringBuilder(str);
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str, '?', 0, false, 6, (Object) null) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append(C603502Gw.LIZIZ(arrayList, "UTF-8"));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            String url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            String strLIZ = LIZ(url);
            List<Header> headers = request.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
            ArrayList arrayList = new ArrayList(headers);
            arrayList.add(new Header("x-luna-is-background-req", String.valueOf(ActivityStack.isAppBackGround() ? 1 : 0)));
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.url(strLIZ);
            builderNewBuilder.headers(arrayList);
            return chain.proceed(builderNewBuilder.build());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.api.lun13", "int", "java/lang/Throwable", ProfileManager.VERSION);
            return chain.proceed(request);
        }
    }
}
