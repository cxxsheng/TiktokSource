package com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapphost.AppbrandConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class SharedPrefsCookiePersistor implements CookiePersistor {
    public final SharedPreferences sharedPreferences;

    @Override // com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public List<Cookie> loadAll() {
        return loadAllBySP();
    }

    @Override // com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void clear() {
        this.sharedPreferences.edit().clear().commit();
    }

    private List<Cookie> loadAllBySP() throws JSONException, IOException {
        ArrayList arrayList = new ArrayList(this.sharedPreferences.getAll().size());
        Iterator<Map.Entry<String, ?>> it = this.sharedPreferences.getAll().entrySet().iterator();
        while (it.hasNext()) {
            Cookie cookieDecode = new SerializableCookie().decode((String) it.next().getValue());
            if (cookieDecode != null) {
                arrayList.add(cookieDecode);
            }
        }
        return arrayList;
    }

    public SharedPrefsCookiePersistor(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    public SharedPrefsCookiePersistor(Context context) {
        this(KVUtil.getSharedPreferences(context, AppbrandConstants.SharePreferences.getCookieSp()));
    }

    public static String createCookieKey(Cookie cookie) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (cookie.secure()) {
            str = "https";
        } else {
            str = "http";
        }
        sb.append(str);
        sb.append("://");
        sb.append(cookie.domain());
        sb.append(cookie.path());
        sb.append("|");
        sb.append(cookie.name());
        return StringBuilderCache.release(sb);
    }

    @Override // com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void removeAll(Collection<Cookie> collection) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Iterator<Cookie> it = collection.iterator();
        while (it.hasNext()) {
            editorEdit.remove(createCookieKey(it.next()));
        }
        editorEdit.commit();
    }

    @Override // com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void saveAll(Collection<Cookie> collection) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        for (Cookie cookie : collection) {
            editorEdit.putString(createCookieKey(cookie), new SerializableCookie().encode(cookie));
        }
        editorEdit.commit();
    }
}
