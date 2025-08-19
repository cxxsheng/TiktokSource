package com.bytedance.android.livesdk.schema;

import X.C0C07;
import X.C281110AtG;
import X.C281120AtH;
import X.C289910BHu;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveMuteEmojiSoundHandler implements IBaseSchemaHandler<C281110AtG> {
    public static final C281120AtH Companion = new Object() { // from class: X.0AtH
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual("webcast_mute_emoji_sound", host);
    }

    private final Map<String, String> getSchemaParams(String str) {
        Uri uri;
        Set<String> queryParameterNames;
        HashMap map = new HashMap();
        if (str == null || str.length() == 0 || (queryParameterNames = (uri = Uri.parse(str)).getQueryParameterNames()) == null) {
            return map;
        }
        for (String str2 : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter == null) {
                queryParameter = "";
            }
            map.put(str2, queryParameter);
        }
        return map;
    }

    private final void muteEmojiSound(C281110AtG c281110AtG) {
        String string;
        Uri uri;
        if (c281110AtG != null && (uri = c281110AtG.getUri()) != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        String str = getSchemaParams(string).get("mute");
        if (str == null) {
            str = "false";
        }
        boolean zEquals = TextUtils.equals(str, "true");
        PluginProperty<Boolean> pluginProperty = C0C07.LLILIL;
        Boolean boolValueOf = Boolean.valueOf(!zEquals);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C281110AtG c281110AtG) {
        if (context == null) {
            ALogger.e("LiveMuteEmojiSoundHandler", "error, context is null");
            return true;
        }
        muteEmojiSound(c281110AtG);
        return true;
    }
}
