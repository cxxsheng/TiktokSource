package com.ss.android.ugc.aweme.music.network.bean;

import X.C1DPY;
import com.bytedance.scene.Scene;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes44.dex */
public final class MusicListRequestParams extends HashMap<String, Object> {
    public static final C1DPY Companion = new Object() { // from class: X.1DPY
    };

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public final MusicListRequestParams contentType(String str) {
        put("content_type", str);
        return this;
    }

    public final MusicListRequestParams creationId(String str) {
        put("creation_id", str);
        return this;
    }

    public final MusicListRequestParams from(String str) {
        put("from", str);
        return this;
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public final MusicListRequestParams labExtras(String str) {
        put("lab_extra", str);
        return this;
    }

    public final MusicListRequestParams microAppId(String str) {
        put("micro_app_id", str);
        return this;
    }

    public final MusicListRequestParams musicAILabAb(String str) {
        put("music_ailab_ab", str);
        return this;
    }

    public final MusicListRequestParams panelSource(Integer num) {
        put("panel_source", num);
        return this;
    }

    public final MusicListRequestParams recommendExtra(String str) {
        put("recommend_extra", str);
        return this;
    }

    public final MusicListRequestParams replaceMusicId(String str) {
        put("replace_music_id", str);
        return this;
    }

    public final MusicListRequestParams zipUri(String str) {
        put("zip_uri", str);
        return this;
    }

    public final MusicListRequestParams channelId(int i) {
        put("channel_id", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public final MusicListRequestParams count(int i) {
        put("count", Integer.valueOf(i));
        return this;
    }

    public final MusicListRequestParams cursor(int i) {
        put("cursor", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final MusicListRequestParams notDuplicate(boolean z) {
        put("not_duplicate", Boolean.valueOf(z));
        return this;
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    public final MusicListRequestParams scene(int i) {
        put(Scene.SCENE_SERVICE, Integer.valueOf(i));
        return this;
    }

    public final MusicListRequestParams shootMode(int i) {
        put("shoot_mode", Integer.valueOf(i));
        return this;
    }

    public final MusicListRequestParams videoDuration(long j) {
        put("video_duration", Long.valueOf(j));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return false;
        }
        return remove((String) obj, obj2);
    }
}
