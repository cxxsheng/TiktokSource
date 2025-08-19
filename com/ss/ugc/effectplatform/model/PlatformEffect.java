package com.ss.ugc.effectplatform.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PlatformEffect implements Serializable {
    public String file_uri;
    public String hint;
    public String hint_uri;
    public String icon_uri;
    public String name;
    public List<String> requirements;
    public List<String> types;

    public final PlatformEffect copy(String str, String str2, String file_uri, String icon_uri, List<String> list, String hint_uri, List<String> list2) {
        Intrinsics.checkNotNullParameter(file_uri, "file_uri");
        Intrinsics.checkNotNullParameter(icon_uri, "icon_uri");
        Intrinsics.checkNotNullParameter(hint_uri, "hint_uri");
        return new PlatformEffect(str, str2, file_uri, icon_uri, list, hint_uri, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformEffect)) {
            return false;
        }
        PlatformEffect platformEffect = (PlatformEffect) obj;
        return Intrinsics.areEqual(this.name, platformEffect.name) && Intrinsics.areEqual(this.hint, platformEffect.hint) && Intrinsics.areEqual(this.file_uri, platformEffect.file_uri) && Intrinsics.areEqual(this.icon_uri, platformEffect.icon_uri) && Intrinsics.areEqual(this.types, platformEffect.types) && Intrinsics.areEqual(this.hint_uri, platformEffect.hint_uri) && Intrinsics.areEqual(this.requirements, platformEffect.requirements);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hint;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.file_uri.hashCode()) * 31) + this.icon_uri.hashCode()) * 31;
        List<String> list = this.types;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.hint_uri.hashCode()) * 31;
        List<String> list2 = this.requirements;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlatformEffect(name=");
        sb.append((Object) this.name);
        sb.append(", hint=");
        sb.append((Object) this.hint);
        sb.append(", file_uri=");
        sb.append(this.file_uri);
        sb.append(", icon_uri=");
        sb.append(this.icon_uri);
        sb.append(", types=");
        sb.append(this.types);
        sb.append(", hint_uri=");
        sb.append(this.hint_uri);
        sb.append(", requirements=");
        sb.append(this.requirements);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFile_uri() {
        return this.file_uri;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getHint_uri() {
        return this.hint_uri;
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getRequirements() {
        return this.requirements;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public PlatformEffect() {
        this(null, null, "", "", null, "", null);
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRequirements(List<String> list) {
        this.requirements = list;
    }

    public final void setTypes(List<String> list) {
        this.types = list;
    }

    public final void setFile_uri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.file_uri = str;
    }

    public final void setHint_uri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hint_uri = str;
    }

    public final void setIcon_uri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.icon_uri = str;
    }

    public final Effect toEffect(List<String> list) {
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        String str = this.name;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        effect.setName(str);
        String str3 = this.hint;
        if (str3 != null) {
            str2 = str3;
        }
        effect.setHint(str2);
        effect.setFile_url(concatPrefixWithUri(list, this.file_uri));
        List<String> arrayList = this.types;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        effect.setTypes(arrayList);
        effect.setHint_icon(concatPrefixWithUri(list, this.hint_uri));
        effect.setIcon_url(concatPrefixWithUri(list, this.icon_uri));
        List<String> arrayList2 = this.requirements;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        effect.setRequirements(arrayList2);
        effect.setId(this.file_uri);
        return effect;
    }

    private final UrlModel concatPrefixWithUri(List<String> list, String str) {
        UrlModel urlModel = new UrlModel(new ArrayList(), null, null, null);
        urlModel.setUri(str);
        if (list == null) {
            return urlModel;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Intrinsics.stringPlus(list.get(i), str));
        }
        urlModel.setUrl_list(arrayList);
        return urlModel;
    }

    public PlatformEffect(String str, String str2, String file_uri, String icon_uri, List<String> list, String hint_uri, List<String> list2) {
        Intrinsics.checkNotNullParameter(file_uri, "file_uri");
        Intrinsics.checkNotNullParameter(icon_uri, "icon_uri");
        Intrinsics.checkNotNullParameter(hint_uri, "hint_uri");
        this.name = str;
        this.hint = str2;
        this.file_uri = file_uri;
        this.icon_uri = icon_uri;
        this.types = list;
        this.hint_uri = hint_uri;
        this.requirements = list2;
    }
}
