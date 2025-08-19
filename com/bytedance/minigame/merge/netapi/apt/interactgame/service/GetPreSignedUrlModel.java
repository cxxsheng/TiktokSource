package com.bytedance.minigame.merge.netapi.apt.interactgame.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GetPreSignedUrlModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final GetPreSignedUrlModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final GetPreSignedUrlModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new GetPreSignedUrlModel(companion.parseModel(jSONObject), json);
        }
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final List<FileListsModel> fileLists;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        /* loaded from: classes43.dex */
        public static final class FileListsModel {
            public static final Companion Companion = new Companion();
            public final JSONObject _rawJson_;
            public String fileName;
            public final String message;
            public final long status;
            public String url;

            @JvmStatic
            public static final FileListsModel parseModel(JSONObject jSONObject) {
                return Companion.parseModel(jSONObject);
            }

            public static final class Companion {
                @JvmStatic
                public final FileListsModel parseModel(JSONObject json) throws RespParamError {
                    Intrinsics.checkNotNullParameter(json, "json");
                    long j = JSONObjectProtectorUtils.getLong(json, "status");
                    String messagePm = JSONObjectProtectorUtils.getString(json, "message");
                    Intrinsics.checkNotNullExpressionValue(messagePm, "messagePm");
                    if (messagePm.length() == 0) {
                        throw new RespParamError("server data:message is empty!");
                    }
                    FileListsModel fileListsModel = new FileListsModel(j, messagePm, json);
                    fileListsModel.fileName = json.optString("fileName", null);
                    fileListsModel.url = json.optString("url", null);
                    return fileListsModel;
                }
            }

            public FileListsModel(long j, String message, JSONObject _rawJson_) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
                this.status = j;
                this.message = message;
                this._rawJson_ = _rawJson_;
            }
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(json, "fileLists");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    FileListsModel.Companion companion = FileListsModel.Companion;
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                    arrayList.add(companion.parseModel(jSONObject));
                }
                return new DataModel(arrayList, json);
            }
        }

        public DataModel(List<FileListsModel> fileLists, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(fileLists, "fileLists");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.fileLists = fileLists;
            this._rawJson_ = _rawJson_;
        }
    }

    public GetPreSignedUrlModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
