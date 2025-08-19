package com.ss.android.ugc.effectmanager.effect.model;

import X.C1104620ek5;
import X.C1394630mHq;
import X.C1394650mHs;
import X.C2315561Fdf;
import X.C2318031Fhe;
import X.InterfaceC1394640mHr;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import com.ss.ugc.effectplatform.model.AuthorThumbModel;
import com.ss.ugc.effectplatform.model.RankingEffectModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public class Effect implements Serializable, Parcelable {
    public static final Parcelable.Creator<Effect> CREATOR = new Creator();
    public String _model_names;
    public List<String> _requirements;
    public List<String> _type;
    public String ad_raw_data;
    public AuthorThumbModel avatar_thumb;
    public List<String> bind_ids;
    public String biz_extra;
    public List<String> challenge;
    public List<? extends Effect> child_effects;
    public List<String> children;
    public List<String> composerPath;
    public String composer_params;
    public List<? extends UrlModel> covers;
    public long created_at;
    public UrlModel designer_avatar;
    public String designer_encrypted_id;
    public String designer_id;
    public String designer_nickname;
    public String device_platform;
    public String effect_id;
    public String effect_source_id;
    public int effect_type;
    public String extra;
    public String extra_tag;
    public UrlModel file_url;
    public long force_insert_position;
    public int force_insert_priority;
    public String grade_key;
    public String hint;
    public UrlModel hint_file;
    public int hint_file_format;
    public UrlModel hint_icon;
    public UrlModel icon_url;
    public String id;
    public String iop_id;
    public boolean isDownloaded;
    public boolean is_busi;
    public boolean is_collected;
    public boolean is_iop;
    public String keywords;
    public String labels;
    public String model_names;
    public String model_names_sec;
    public List<String> music;
    public String name;
    public String nickname;
    public String original_effect_id;
    public String panel;
    public String parent;
    public String platformVersion;
    public int provider;
    public long ptime;
    public List<? extends RankingEffectModel> ranking_List;
    public String recId;
    public long rec_tag;
    public List<RemoteAssetModel> remote_asset_list;
    public List<String> requirements;
    public List<String> requirements_sec;
    public String resource_id;
    public String schema;
    public String sdk_extra;
    public String searchType;
    public String server_extra;
    public int source;
    public List<String> tags;
    public String tags_updated_at;
    public long taskStartWaitDuration;
    public List<String> types;
    public List<String> types_sec;
    public String unzipPath;
    public boolean updated;
    public long use_number;
    public long used_count;
    public List<String> videoPlayURLs;
    public String zipPath;
    public long zipSize;

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<Effect> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Effect createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            UrlModel urlModel = (UrlModel) parcel.readParcelable(Effect.class.getClassLoader());
            UrlModel urlModel2 = (UrlModel) parcel.readParcelable(Effect.class.getClassLoader());
            UrlModel urlModel3 = (UrlModel) parcel.readParcelable(Effect.class.getClassLoader());
            UrlModel urlModel4 = (UrlModel) parcel.readParcelable(Effect.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList6 = parcel.createStringArrayList();
            int i2 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList3.add(parcel.readParcelable(Effect.class.getClassLoader()));
            }
            String string6 = parcel.readString();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList7 = parcel.createStringArrayList();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            String string15 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            String string16 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList8 = parcel.createStringArrayList();
            long j = parcel.readLong();
            String string17 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList9 = parcel.createStringArrayList();
            long j2 = parcel.readLong();
            String string18 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList10 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList11 = parcel.createStringArrayList();
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            boolean z3 = parcel.readInt() != 0;
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            String string24 = parcel.readString();
            String string25 = parcel.readString();
            String string26 = parcel.readString();
            String string27 = parcel.readString();
            String string28 = parcel.readString();
            String string29 = parcel.readString();
            ArrayList arrayList4 = null;
            AuthorThumbModel authorThumbModelCreateFromParcel = parcel.readInt() == 0 ? null : AuthorThumbModel.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i6 = parcel.readInt();
                arrayList = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList.add(parcel.readParcelable(Effect.class.getClassLoader()));
                }
            }
            String string30 = parcel.readString();
            int i8 = parcel.readInt();
            long j3 = parcel.readLong();
            String string31 = parcel.readString();
            long j4 = parcel.readLong();
            UrlModel urlModel5 = (UrlModel) parcel.readParcelable(Effect.class.getClassLoader());
            String string32 = parcel.readString();
            long j5 = parcel.readLong();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i9 = parcel.readInt();
                arrayList2 = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList2.add(parcel.readParcelable(Effect.class.getClassLoader()));
                }
            }
            String string33 = parcel.readString();
            long j6 = parcel.readLong();
            int i11 = parcel.readInt();
            long j7 = parcel.readLong();
            boolean z4 = parcel.readInt() != 0;
            String string34 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i12 = parcel.readInt();
                arrayList4 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList4.add(RemoteAssetModel.CREATOR.createFromParcel(parcel));
                }
            }
            return new Effect(string, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string2, string3, string4, urlModel, urlModel2, urlModel3, urlModel4, i, arrayListCreateStringArrayList3, arrayListCreateStringArrayList4, arrayListCreateStringArrayList5, string5, arrayListCreateStringArrayList6, arrayList3, string6, i4, i5, string7, string8, string9, string10, arrayListCreateStringArrayList7, string11, string12, string13, string14, z, string15, z2, string16, arrayListCreateStringArrayList8, j, string17, arrayListCreateStringArrayList9, j2, string18, arrayListCreateStringArrayList10, arrayListCreateStringArrayList11, string19, string20, z3, string21, string22, string23, string24, string25, string26, string27, string28, string29, authorThumbModelCreateFromParcel, arrayList, string30, i8, j3, string31, j4, urlModel5, string32, j5, arrayList2, string33, j6, i11, j7, z4, string34, arrayList4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Effect[] newArray(int i) {
            return new Effect[i];
        }
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.name);
        out.writeStringList(this._requirements);
        out.writeStringList(this.requirements_sec);
        out.writeString(this.hint);
        out.writeString(this.id);
        out.writeString(this.effect_id);
        out.writeParcelable(this.file_url, i);
        out.writeParcelable(this.icon_url, i);
        out.writeParcelable(this.hint_icon, i);
        out.writeParcelable(this.hint_file, i);
        out.writeInt(this.hint_file_format);
        out.writeStringList(this._type);
        out.writeStringList(this.types_sec);
        out.writeStringList(this.tags);
        out.writeString(this.tags_updated_at);
        out.writeStringList(this.children);
        List<? extends Effect> list = this.child_effects;
        out.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeString(this.parent);
        out.writeInt(this.effect_type);
        out.writeInt(this.source);
        out.writeString(this.designer_id);
        out.writeString(this.designer_encrypted_id);
        out.writeString(this.device_platform);
        out.writeString(this.schema);
        out.writeStringList(this.music);
        out.writeString(this.extra);
        out.writeString(this.sdk_extra);
        out.writeString(this.ad_raw_data);
        out.writeString(this.composer_params);
        out.writeInt(this.is_busi ? 1 : 0);
        out.writeString(this.iop_id);
        out.writeInt(this.is_iop ? 1 : 0);
        out.writeString(this.resource_id);
        out.writeStringList(this.bind_ids);
        out.writeLong(this.ptime);
        out.writeString(this.grade_key);
        out.writeStringList(this.challenge);
        out.writeLong(this.use_number);
        out.writeString(this.extra_tag);
        out.writeStringList(this.videoPlayURLs);
        out.writeStringList(this.composerPath);
        out.writeString(this.zipPath);
        out.writeString(this.unzipPath);
        out.writeInt(this.isDownloaded ? 1 : 0);
        out.writeString(this.panel);
        out.writeString(this.searchType);
        out.writeString(this.effect_source_id);
        out.writeString(this.platformVersion);
        out.writeString(this.recId);
        out.writeString(this._model_names);
        out.writeString(this.model_names_sec);
        out.writeString(this.original_effect_id);
        out.writeString(this.nickname);
        AuthorThumbModel authorThumbModel = this.avatar_thumb;
        if (authorThumbModel == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            authorThumbModel.writeToParcel(out, i);
        }
        List<? extends RankingEffectModel> list2 = this.ranking_List;
        if (list2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list2.size());
            Iterator<? extends RankingEffectModel> it2 = list2.iterator();
            while (it2.hasNext()) {
                out.writeParcelable(it2.next(), i);
            }
        }
        out.writeString(this.server_extra);
        out.writeInt(this.force_insert_priority);
        out.writeLong(this.force_insert_position);
        out.writeString(this.labels);
        out.writeLong(this.rec_tag);
        out.writeParcelable(this.designer_avatar, i);
        out.writeString(this.designer_nickname);
        out.writeLong(this.used_count);
        List<? extends UrlModel> list3 = this.covers;
        if (list3 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list3.size());
            Iterator<? extends UrlModel> it3 = list3.iterator();
            while (it3.hasNext()) {
                out.writeParcelable(it3.next(), i);
            }
        }
        out.writeString(this.keywords);
        out.writeLong(this.created_at);
        out.writeInt(this.provider);
        out.writeLong(this.zipSize);
        out.writeInt(this.is_collected ? 1 : 0);
        out.writeString(this.biz_extra);
        List<RemoteAssetModel> list4 = this.remote_asset_list;
        if (list4 == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list4.size());
        Iterator<RemoteAssetModel> it4 = list4.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(out, i);
        }
    }

    public String getAd_raw_data() {
        return this.ad_raw_data;
    }

    public AuthorThumbModel getAvatar_thumb() {
        return this.avatar_thumb;
    }

    public List<String> getBind_ids() {
        return this.bind_ids;
    }

    public String getBiz_extra() {
        return this.biz_extra;
    }

    public List<String> getChallenge() {
        return this.challenge;
    }

    public List<Effect> getChild_effects() {
        return this.child_effects;
    }

    public List<String> getChildren() {
        return this.children;
    }

    public List<String> getComposerPath() {
        return this.composerPath;
    }

    public String getComposer_params() {
        return this.composer_params;
    }

    public List<UrlModel> getCovers() {
        return this.covers;
    }

    public long getCreated_at() {
        return this.created_at;
    }

    public UrlModel getDesigner_avatar() {
        return this.designer_avatar;
    }

    public String getDesigner_encrypted_id() {
        return this.designer_encrypted_id;
    }

    public String getDesigner_id() {
        return this.designer_id;
    }

    public String getDesigner_nickname() {
        return this.designer_nickname;
    }

    public String getDevice_platform() {
        return this.device_platform;
    }

    public String getEffect_id() {
        return this.effect_id;
    }

    public String getEffect_source_id() {
        return this.effect_source_id;
    }

    public int getEffect_type() {
        return this.effect_type;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getExtra_tag() {
        return this.extra_tag;
    }

    public UrlModel getFile_url() {
        return this.file_url;
    }

    public long getForce_insert_position() {
        return this.force_insert_position;
    }

    public int getForce_insert_priority() {
        return this.force_insert_priority;
    }

    public String getGrade_key() {
        return this.grade_key;
    }

    public String getHint() {
        return this.hint;
    }

    public UrlModel getHint_file() {
        return this.hint_file;
    }

    public int getHint_file_format() {
        return this.hint_file_format;
    }

    public UrlModel getHint_icon() {
        return this.hint_icon;
    }

    public UrlModel getIcon_url() {
        return this.icon_url;
    }

    public String getId() {
        return this.id;
    }

    public final String getInternalModelNames$effect_model_release() {
        return this._model_names;
    }

    public final List<String> getInternalRequirements$effect_model_release() {
        return this._requirements;
    }

    public final List<String> getInternalType$effect_model_release() {
        return this._type;
    }

    public String getIop_id() {
        return this.iop_id;
    }

    public String getKeywords() {
        return this.keywords;
    }

    public String getLabels() {
        return this.labels;
    }

    public String getModel_names_sec() {
        return this.model_names_sec;
    }

    public List<String> getMusic() {
        return this.music;
    }

    public String getName() {
        return this.name;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOriginal_effect_id() {
        return this.original_effect_id;
    }

    public String getPanel() {
        return this.panel;
    }

    public String getParent() {
        return this.parent;
    }

    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    public int getProvider() {
        return this.provider;
    }

    public long getPtime() {
        return this.ptime;
    }

    public List<RankingEffectModel> getRanking_List() {
        return this.ranking_List;
    }

    public String getRecId() {
        return this.recId;
    }

    public long getRec_tag() {
        return this.rec_tag;
    }

    public List<RemoteAssetModel> getRemote_asset_list() {
        return this.remote_asset_list;
    }

    public final List<String> getRequirements_sec() {
        return this.requirements_sec;
    }

    public String getResource_id() {
        return this.resource_id;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getSdk_extra() {
        return this.sdk_extra;
    }

    public String getSearchType() {
        return this.searchType;
    }

    public String getServer_extra() {
        return this.server_extra;
    }

    public int getSource() {
        return this.source;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getTags_updated_at() {
        return this.tags_updated_at;
    }

    public final long getTaskStartWaitDuration() {
        return this.taskStartWaitDuration;
    }

    public final List<String> getTypes_sec() {
        return this.types_sec;
    }

    public String getUnzipPath() {
        return this.unzipPath;
    }

    public final boolean getUpdated() {
        return this.updated;
    }

    public long getUse_number() {
        return this.use_number;
    }

    public long getUsed_count() {
        return this.used_count;
    }

    public List<String> getVideoPlayURLs() {
        return this.videoPlayURLs;
    }

    public String getZipPath() {
        return this.zipPath;
    }

    public long getZipSize() {
        return this.zipSize;
    }

    public boolean isDownloaded() {
        return this.isDownloaded;
    }

    public boolean is_busi() {
        return this.is_busi;
    }

    public boolean is_collected() {
        return this.is_collected;
    }

    public boolean is_iop() {
        return this.is_iop;
    }

    public Effect(String name, List<String> _requirements, List<String> list, String hint, String id, String effect_id, UrlModel file_url, UrlModel icon_url, UrlModel hint_icon, UrlModel hint_file, int i, List<String> _type, List<String> list2, List<String> list3, String tags_updated_at, List<String> list4, List<? extends Effect> child_effects, String str, int i2, int i3, String designer_id, String designer_encrypted_id, String device_platform, String schema, List<String> list5, String str2, String sdk_extra, String ad_raw_data, String composer_params, boolean z, String iop_id, boolean z2, String resource_id, List<String> list6, long j, String grade_key, List<String> list7, long j2, String str3, List<String> list8, List<String> list9, String zipPath, String unzipPath, boolean z3, String panel, String searchType, String str4, String platformVersion, String str5, String str6, String str7, String str8, String str9, AuthorThumbModel authorThumbModel, List<? extends RankingEffectModel> list10, String str10, int i4, long j3, String str11, long j4, UrlModel designer_avatar, String str12, long j5, List<? extends UrlModel> list11, String str13, long j6, int i5, long j7, boolean z4, String biz_extra, List<RemoteAssetModel> list12) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(_requirements, "_requirements");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(effect_id, "effect_id");
        Intrinsics.checkNotNullParameter(file_url, "file_url");
        Intrinsics.checkNotNullParameter(icon_url, "icon_url");
        Intrinsics.checkNotNullParameter(hint_icon, "hint_icon");
        Intrinsics.checkNotNullParameter(hint_file, "hint_file");
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(tags_updated_at, "tags_updated_at");
        Intrinsics.checkNotNullParameter(child_effects, "child_effects");
        Intrinsics.checkNotNullParameter(designer_id, "designer_id");
        Intrinsics.checkNotNullParameter(designer_encrypted_id, "designer_encrypted_id");
        Intrinsics.checkNotNullParameter(device_platform, "device_platform");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sdk_extra, "sdk_extra");
        Intrinsics.checkNotNullParameter(ad_raw_data, "ad_raw_data");
        Intrinsics.checkNotNullParameter(composer_params, "composer_params");
        Intrinsics.checkNotNullParameter(iop_id, "iop_id");
        Intrinsics.checkNotNullParameter(resource_id, "resource_id");
        Intrinsics.checkNotNullParameter(grade_key, "grade_key");
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(unzipPath, "unzipPath");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(platformVersion, "platformVersion");
        Intrinsics.checkNotNullParameter(designer_avatar, "designer_avatar");
        Intrinsics.checkNotNullParameter(biz_extra, "biz_extra");
        this.name = name;
        this._requirements = _requirements;
        this.requirements_sec = list;
        this.hint = hint;
        this.id = id;
        this.effect_id = effect_id;
        this.file_url = file_url;
        this.icon_url = icon_url;
        this.hint_icon = hint_icon;
        this.hint_file = hint_file;
        this.hint_file_format = i;
        this._type = _type;
        this.types_sec = list2;
        this.tags = list3;
        this.tags_updated_at = tags_updated_at;
        this.children = list4;
        this.child_effects = child_effects;
        this.parent = str;
        this.effect_type = i2;
        this.source = i3;
        this.designer_id = designer_id;
        this.designer_encrypted_id = designer_encrypted_id;
        this.device_platform = device_platform;
        this.schema = schema;
        this.music = list5;
        this.extra = str2;
        this.sdk_extra = sdk_extra;
        this.ad_raw_data = ad_raw_data;
        this.composer_params = composer_params;
        this.is_busi = z;
        this.iop_id = iop_id;
        this.is_iop = z2;
        this.resource_id = resource_id;
        this.bind_ids = list6;
        this.ptime = j;
        this.grade_key = grade_key;
        this.challenge = list7;
        this.use_number = j2;
        this.extra_tag = str3;
        this.videoPlayURLs = list8;
        this.composerPath = list9;
        this.zipPath = zipPath;
        this.unzipPath = unzipPath;
        this.isDownloaded = z3;
        this.panel = panel;
        this.searchType = searchType;
        this.effect_source_id = str4;
        this.platformVersion = platformVersion;
        this.recId = str5;
        this._model_names = str6;
        this.model_names_sec = str7;
        this.original_effect_id = str8;
        this.nickname = str9;
        this.avatar_thumb = authorThumbModel;
        this.ranking_List = list10;
        this.server_extra = str10;
        this.force_insert_priority = i4;
        this.force_insert_position = j3;
        this.labels = str11;
        this.rec_tag = j4;
        this.designer_avatar = designer_avatar;
        this.designer_nickname = str12;
        this.used_count = j5;
        this.covers = list11;
        this.keywords = str13;
        this.created_at = j6;
        this.provider = i5;
        this.zipSize = j7;
        this.is_collected = z4;
        this.biz_extra = biz_extra;
        this.remote_asset_list = list12;
        this.requirements = new ArrayList();
        this.types = new ArrayList();
    }

    public String getAdRawData() {
        return getAd_raw_data();
    }

    public List<String> getBindIds() {
        return getBind_ids();
    }

    public String getBizExtra() {
        return getBiz_extra();
    }

    public String getComposerParams() {
        return getComposer_params();
    }

    public String getDesignerEncryptedId() {
        return getDesigner_encrypted_id();
    }

    public String getDesignerId() {
        return getDesigner_id();
    }

    public String getDevicePlatform() {
        return getDevice_platform();
    }

    public String getEffectId() {
        return getEffect_id();
    }

    public int getEffectType() {
        return getEffect_type();
    }

    public UrlModel getFileUrl() {
        return getFile_url();
    }

    public String getGradeKey() {
        return getGrade_key();
    }

    public UrlModel getHintFile() {
        return getHint_file();
    }

    public int getHintFileFormat() {
        return getHint_file_format();
    }

    public UrlModel getHintIcon() {
        return getHint_icon();
    }

    public UrlModel getIconUrl() {
        return getIcon_url();
    }

    public String getIopId() {
        return getIop_id();
    }

    public String getModelNames() {
        return getModel_names();
    }

    public String getParentId() {
        return getParent();
    }

    public long getPublishTime() {
        return getPtime();
    }

    public List<RemoteAssetModel> getRemoteAssetList() {
        return getRemote_asset_list();
    }

    public String getResourceId() {
        return getResource_id();
    }

    public String getSdkExtra() {
        return getSdk_extra();
    }

    public String getTagsUpdatedAt() {
        return getTags_updated_at();
    }

    public boolean isBusiness() {
        return is_busi();
    }

    public boolean isIsIop() {
        return is_iop();
    }

    public final List<Effect> getChildEffects() {
        List<Effect> child_effects = getChild_effects();
        if (!child_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(child_effects);
        }
        return new ArrayList();
    }

    public int hashCode() {
        return (((getId().hashCode() * 31) + getEffect_id().hashCode()) * 31) + getResource_id().hashCode();
    }

    public final String getModel_names() {
        String model_names_sec;
        String strLIZ;
        String str = this._model_names;
        if ((str == null || StringsKt__StringsKt.isBlank(str)) && (model_names_sec = getModel_names_sec()) != null && !StringsKt__StringsKt.isBlank(model_names_sec)) {
            InterfaceC1394640mHr interfaceC1394640mHr = C1394630mHq.LIZ;
            if (interfaceC1394640mHr == null) {
                strLIZ = null;
            } else {
                strLIZ = interfaceC1394640mHr.LIZ(getModel_names_sec());
            }
            this._model_names = strLIZ;
        }
        String str2 = this._model_names;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            return this._model_names;
        }
        return this.model_names;
    }

    public List<String> getRequirements() {
        List<String> list;
        List<String> arrayList;
        List<String> list2 = this.requirements_sec;
        if (list2 != null && !list2.isEmpty() && ((list = this.requirements_sec) == null || list.size() != this._requirements.size())) {
            InterfaceC1394640mHr interfaceC1394640mHr = C1394630mHq.LIZ;
            if (interfaceC1394640mHr == null || (arrayList = C1394650mHs.LIZ(interfaceC1394640mHr, this.requirements_sec)) == null) {
                arrayList = new ArrayList<>();
            }
            this._requirements = arrayList;
        }
        if (this._requirements.isEmpty()) {
            return this.requirements;
        }
        return this._requirements;
    }

    public List<String> getTypes() {
        List<String> list;
        List<String> arrayList;
        List<String> list2 = this.types_sec;
        if (list2 != null && !list2.isEmpty() && ((list = this.types_sec) == null || list.size() != this._type.size())) {
            InterfaceC1394640mHr interfaceC1394640mHr = C1394630mHq.LIZ;
            if (interfaceC1394640mHr == null || (arrayList = C1394650mHs.LIZ(interfaceC1394640mHr, this.types_sec)) == null) {
                arrayList = new ArrayList<>();
            }
            this._type = arrayList;
        }
        if (this._type.isEmpty()) {
            return this.types;
        }
        return this._type;
    }

    public final boolean verifySign() {
        String extra = getExtra();
        if (extra == null) {
            extra = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getId());
        sb.append("swv2naghkXiK5usX");
        sb.append(extra);
        byte[] bytes = StringBuilderCache.release(sb).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        boolean zAreEqual = Intrinsics.areEqual(C1104620ek5.LIZ(C2315561Fdf.LIZ(bytes)), getExtra_tag());
        if (!zAreEqual) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus(getEffect_id(), " verify failed");
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("EffectData", strStringPlus, null);
        }
        return zAreEqual;
    }

    public Effect() {
        this("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
    }

    public String toString() {
        return "Effect(name='" + getName() + "', _requirements=" + this._requirements + ", requirements_sec=" + this.requirements_sec + ", hint='" + getHint() + "', id='" + getId() + "', original_effect_id='" + ((Object) getOriginal_effect_id()) + "', effect_id='" + getEffect_id() + "', file_url=" + getFile_url() + ", icon_url=" + getIcon_url() + ", hint_icon=" + getHint_icon() + ", hint_file=" + getHint_file() + ", hint_file_format=" + getHint_file_format() + ", _type=" + this._type + ", types_sec=" + this.types_sec + ", tags=" + getTags() + ", tags_updated_at='" + getTags_updated_at() + "', children=" + getChildren() + ", child_effects=" + getChild_effects() + ", parent=" + ((Object) getParent()) + ", effect_type=" + getEffect_type() + ", source=" + getSource() + ", designer_id='" + getDesigner_id() + "', designer_encrypted_id='" + getDesigner_encrypted_id() + "', device_platform='" + getDevice_platform() + "', schema='" + getSchema() + "', music=" + getMusic() + ", extra='" + ((Object) getExtra()) + "', sdk_extra='" + getSdk_extra() + "', ad_raw_data='" + getAd_raw_data() + "', composer_params='" + getComposer_params() + "', is_busi=" + is_busi() + ", iop_id='" + getIop_id() + "', is_iop=" + is_iop() + ", resource_id='" + getResource_id() + "', bind_ids=" + getBind_ids() + ", publish_time=" + getPtime() + ", grade_key='" + getGrade_key() + "', composerPath=" + getComposerPath() + ", zipPath='" + getZipPath() + "', unzipPath='" + getUnzipPath() + "', isDownloaded=" + isDownloaded() + ", panel='" + getPanel() + "', recId=" + ((Object) getRecId()) + ", _model_names=" + ((Object) this._model_names) + ", model_names_sec='" + ((Object) getModel_names_sec()) + "', labels='" + ((Object) getLabels()) + "', rec_tag='" + getRec_tag() + "', designer_avatar=" + getDesigner_avatar() + ", designer_nickname=" + ((Object) getDesigner_nickname()) + ", used_count=" + getUsed_count() + ", covers=" + getCovers() + ", keywords=" + ((Object) getKeywords()) + ", created_at=" + getCreated_at() + ", provider=" + getProvider() + ", zipSize=" + getZipSize() + ", modelNames=" + ((Object) getModel_names()) + ", is_collected=" + is_collected() + ", biz_extra=" + getBiz_extra() + ", RemoteAssetList=" + getRemote_asset_list() + ')';
    }

    public void setAvatar_thumb(AuthorThumbModel authorThumbModel) {
        this.avatar_thumb = authorThumbModel;
    }

    public void setBindIds(List<String> list) {
        setBind_ids(list);
    }

    public void setBind_ids(List<String> list) {
        this.bind_ids = list;
    }

    public void setBusiness(boolean z) {
        set_busi(z);
    }

    public void setChallenge(List<String> list) {
        this.challenge = list;
    }

    public void setChildren(List<String> list) {
        this.children = list;
    }

    public void setComposerPath(List<String> list) {
        this.composerPath = list;
    }

    public void setCovers(List<? extends UrlModel> list) {
        this.covers = list;
    }

    public void setCreated_at(long j) {
        this.created_at = j;
    }

    public void setDesigner_nickname(String str) {
        this.designer_nickname = str;
    }

    public void setDownloaded(boolean z) {
        this.isDownloaded = z;
    }

    public void setEffectType(int i) {
        setEffect_type(i);
    }

    public void setEffect_source_id(String str) {
        this.effect_source_id = str;
    }

    public void setEffect_type(int i) {
        this.effect_type = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setExtra_tag(String str) {
        this.extra_tag = str;
    }

    public void setForce_insert_position(long j) {
        this.force_insert_position = j;
    }

    public void setForce_insert_priority(int i) {
        this.force_insert_priority = i;
    }

    public void setHintFileFormat(int i) {
        setHint_file_format(i);
    }

    public void setHint_file_format(int i) {
        this.hint_file_format = i;
    }

    public void setIsIop(boolean z) {
        set_iop(z);
    }

    public void setKeywords(String str) {
        this.keywords = str;
    }

    public void setLabels(String str) {
        this.labels = str;
    }

    public void setModelNames(String str) {
        setModel_names(str);
    }

    public void setModel_names_sec(String str) {
        this.model_names_sec = str;
    }

    public void setMusic(List<String> list) {
        this.music = list;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOriginal_effect_id(String str) {
        this.original_effect_id = str;
    }

    public void setParent(String str) {
        this.parent = str;
    }

    public void setParentId(String str) {
        setParent(str);
    }

    public void setProvider(int i) {
        this.provider = i;
    }

    public void setPtime(long j) {
        this.ptime = j;
    }

    public void setPublishTime(long j) {
        setPtime(j);
    }

    public void setRanking_List(List<? extends RankingEffectModel> list) {
        this.ranking_List = list;
    }

    public void setRecId(String str) {
        this.recId = str;
    }

    public void setRec_tag(long j) {
        this.rec_tag = j;
    }

    public void setRemoteAssetList(List<RemoteAssetModel> list) {
        setRemote_asset_list(list);
    }

    public void setRemote_asset_list(List<RemoteAssetModel> list) {
        this.remote_asset_list = list;
    }

    public final void setRequirements_sec(List<String> list) {
        this.requirements_sec = list;
    }

    public void setServer_extra(String str) {
        this.server_extra = str;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTaskStartWaitDuration(long j) {
        this.taskStartWaitDuration = j;
    }

    public final void setTypes_sec(List<String> list) {
        this.types_sec = list;
    }

    public final void setUpdated(boolean z) {
        this.updated = z;
    }

    public void setUse_number(long j) {
        this.use_number = j;
    }

    public void setUsed_count(long j) {
        this.used_count = j;
    }

    public void setVideoPlayURLs(List<String> list) {
        this.videoPlayURLs = list;
    }

    public void setZipSize(long j) {
        this.zipSize = j;
    }

    public void set_busi(boolean z) {
        this.is_busi = z;
    }

    public void set_collected(boolean z) {
        this.is_collected = z;
    }

    public void set_iop(boolean z) {
        this.is_iop = z;
    }

    public void setAd_raw_data(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ad_raw_data = str;
    }

    public void setBiz_extra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.biz_extra = str;
    }

    public void setChild_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.child_effects = list;
    }

    public void setComposer_params(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.composer_params = str;
    }

    public void setDesigner_avatar(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<set-?>");
        this.designer_avatar = urlModel;
    }

    public void setDesigner_encrypted_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.designer_encrypted_id = str;
    }

    public void setDesigner_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.designer_id = str;
    }

    public void setDevice_platform(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device_platform = str;
    }

    public void setEffect_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effect_id = str;
    }

    public void setFile_url(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<set-?>");
        this.file_url = urlModel;
    }

    public void setGrade_key(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.grade_key = str;
    }

    public void setHint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hint = str;
    }

    public void setHint_file(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<set-?>");
        this.hint_file = urlModel;
    }

    public void setHint_icon(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<set-?>");
        this.hint_icon = urlModel;
    }

    public void setIcon_url(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<set-?>");
        this.icon_url = urlModel;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public void setIop_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iop_id = str;
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public void setPanel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.panel = str;
    }

    public final void setPlatformVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platformVersion = str;
    }

    public void setResource_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resource_id = str;
    }

    public void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }

    public void setSdk_extra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdk_extra = str;
    }

    public void setSearchType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchType = str;
    }

    public void setTags_updated_at(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tags_updated_at = str;
    }

    public void setUnzipPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unzipPath = str;
    }

    public void setZipPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zipPath = str;
    }

    public void setAdRawData(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setAd_raw_data(value);
    }

    public void setBizExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setBiz_extra(value);
    }

    public final void setChildEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setChild_effects(value);
    }

    public void setComposerParams(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setComposer_params(value);
    }

    public void setDesignerEncryptedId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setDesigner_encrypted_id(value);
    }

    public void setDesignerId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setDesigner_id(value);
    }

    public void setDevicePlatform(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setDevice_platform(value);
    }

    public void setEffectId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEffect_id(value);
    }

    public void setFileUrl(UrlModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setFile_url(value);
    }

    public void setGradeKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setGrade_key(value);
    }

    public void setHintFile(UrlModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setHint_file(value);
    }

    public void setHintIcon(UrlModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setHint_icon(value);
    }

    public void setIconUrl(UrlModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setIcon_url(value);
    }

    public void setIopId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setIop_id(value);
    }

    public final void setModel_names(String str) {
        this.model_names = str;
        if (EffectBeanAb.INSTANCE.isFixEffectModelNames()) {
            this._model_names = str;
        }
    }

    public void setResourceId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setResource_id(value);
    }

    public void setSdkExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setSdk_extra(value);
    }

    public void setTagsUpdatedAt(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setTags_updated_at(value);
    }

    public void setRequirements(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.requirements = value;
        if (EffectBeanAb.INSTANCE.isFixEffectParcelRequirements()) {
            this._requirements = value;
        }
    }

    public void setTypes(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.types = value;
        if (EffectBeanAb.INSTANCE.isFixEffectParcelTypes()) {
            this._type = value;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Effect)) {
            return false;
        }
        Effect effect = (Effect) obj;
        if (Intrinsics.areEqual(getId(), effect.getId()) && Intrinsics.areEqual(getEffect_id(), effect.getEffect_id()) && Intrinsics.areEqual(getResource_id(), effect.getResource_id())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Effect(Effect otherEffect) {
        this(otherEffect.getName(), otherEffect._requirements, otherEffect.requirements_sec, otherEffect.getHint(), otherEffect.getId(), otherEffect.getEffect_id(), otherEffect.getFile_url(), otherEffect.getIcon_url(), otherEffect.getHint_icon(), otherEffect.getHint_file(), otherEffect.getHint_file_format(), otherEffect._type, otherEffect.types_sec, otherEffect.getTags(), otherEffect.getTags_updated_at(), otherEffect.getChildren(), otherEffect.getChild_effects(), otherEffect.getParent(), otherEffect.getEffect_type(), otherEffect.getSource(), otherEffect.getDesigner_id(), otherEffect.getDesigner_encrypted_id(), otherEffect.getDevice_platform(), otherEffect.getSchema(), otherEffect.getMusic(), otherEffect.getExtra(), otherEffect.getSdk_extra(), otherEffect.getAd_raw_data(), otherEffect.getComposer_params(), otherEffect.is_busi(), otherEffect.getIop_id(), otherEffect.is_iop(), otherEffect.getResource_id(), otherEffect.getBind_ids(), otherEffect.getPtime(), otherEffect.getGrade_key(), otherEffect.getChallenge(), otherEffect.getUse_number(), otherEffect.getExtra_tag(), otherEffect.getVideoPlayURLs(), otherEffect.getComposerPath(), otherEffect.getZipPath(), otherEffect.getUnzipPath(), otherEffect.isDownloaded(), otherEffect.getPanel(), otherEffect.getSearchType(), otherEffect.getEffect_source_id(), otherEffect.platformVersion, otherEffect.getRecId(), otherEffect._model_names, otherEffect.getModel_names_sec(), otherEffect.getOriginal_effect_id(), otherEffect.getNickname(), otherEffect.getAvatar_thumb(), otherEffect.getRanking_List(), otherEffect.getServer_extra(), otherEffect.getForce_insert_priority(), otherEffect.getForce_insert_position(), otherEffect.getLabels(), otherEffect.getRec_tag(), otherEffect.getDesigner_avatar(), otherEffect.getDesigner_nickname(), otherEffect.getUsed_count(), otherEffect.getCovers(), otherEffect.getKeywords(), otherEffect.getCreated_at(), otherEffect.getProvider(), otherEffect.getZipSize(), otherEffect.is_collected(), otherEffect.getBiz_extra(), otherEffect.getRemote_asset_list());
        Intrinsics.checkNotNullParameter(otherEffect, "otherEffect");
        setRequirements(otherEffect.getRequirements());
        setTypes(otherEffect.getTypes());
        setModel_names(otherEffect.getModel_names());
    }
}
