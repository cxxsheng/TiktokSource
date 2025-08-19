package com.ss.android.ugc.aweme.familiar.adapter;

import O.O;
import X.C02P3;
import X.C20462514vM;
import X.C403190Fkg;
import X.InterfaceC20462714vO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.ugc.aweme.MetaInfoStruct;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SocialAwemeTypeAdapterFactory implements TypeAdapterFactory {

    public static final class AwemeTypeAdapter<T> extends TypeAdapter<T> {
        public final TypeAdapter<T> LIZ;

        public AwemeTypeAdapter(TypeAdapter<T> delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.LIZ = delegate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final T com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            final ?? r5;
            Intrinsics.checkNotNullParameter(reader, "reader");
            long jCurrentTimeMillis = System.currentTimeMillis();
            T tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(reader);
            if (!(tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ instanceof Aweme) || (r5 = (T) ((Aweme) tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___)) == 0) {
                return null;
            }
            if (C20462514vM.LIZ(r5, new InterfaceC20462714vO() { // from class: X.14vK
                @Override // X.InterfaceC20462714vO
                public final void onEmpty() {
                    String str = C20462514vM.LIZ;
                    Aweme aweme = r5;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Set<String> set = C20462514vM.LIZIZ;
                    if (!CollectionsKt___CollectionsKt.contains(set, aweme.getAid())) {
                        String aid = aweme.getAid();
                        if (aid != null) {
                            set.add(aid);
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("aid", aweme.getAid());
                        eventMapBuilderNewBuilder.appendParam("logid", aweme.getRequestId());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("meta_info_response_empty", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.util.SocialFieldCheckUtil", "com.ss.android.ugc.aweme.familiar.util.SocialFieldCheckUtil", "mobMetaInfoEmpty", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                        SocialLog.LIZ.LIZLLL("meta_info_response_empty", O.C("logid=", aweme.getRequestId(), " aid=", aweme.getAid()));
                    }
                }

                @Override // X.InterfaceC20462714vO
                public final void LIZ() {
                    Long lValueOf;
                    String str;
                    Long lValueOf2;
                    Long lValueOf3;
                    String str2;
                    String str3;
                    String str4;
                    Long lValueOf4;
                    String str5;
                    String str6 = C20462514vM.LIZ;
                    Aweme aweme = r5;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append('_');
                    MetaInfoStruct metaInfoStruct = aweme.metaInfo;
                    Long lValueOf5 = null;
                    if (metaInfoStruct != null) {
                        lValueOf = Long.valueOf(metaInfoStruct.source);
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    String strRelease = StringBuilderCache.release(sb);
                    Set<String> set = C20462514vM.LIZJ;
                    if (!set.contains(strRelease)) {
                        set.add(strRelease);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("logid", aweme.getRequestId());
                        eventMapBuilderNewBuilder.appendParam("aid", aweme.getAid());
                        MetaInfoStruct metaInfoStruct2 = aweme.metaInfo;
                        if (metaInfoStruct2 != null) {
                            str = metaInfoStruct2.secUid;
                        } else {
                            str = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("sec_uid", str);
                        MetaInfoStruct metaInfoStruct3 = aweme.metaInfo;
                        if (metaInfoStruct3 != null) {
                            lValueOf2 = Long.valueOf(metaInfoStruct3.source);
                        } else {
                            lValueOf2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("source", lValueOf2);
                        MetaInfoStruct metaInfoStruct4 = aweme.metaInfo;
                        if (metaInfoStruct4 != null) {
                            lValueOf3 = Long.valueOf(metaInfoStruct4.reqTime);
                        } else {
                            lValueOf3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("req_time", lValueOf3);
                        String str7 = "0";
                        if (aweme.generalLabel == null) {
                            str2 = "0";
                        } else {
                            str2 = ProfileManager.VERSION;
                        }
                        eventMapBuilderNewBuilder.appendParam("has_generalLabel", str2);
                        if (aweme.getRelationLabel() == null) {
                            str3 = "0";
                        } else {
                            str3 = ProfileManager.VERSION;
                        }
                        eventMapBuilderNewBuilder.appendParam("has_relationLabel", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("meta_info_diff_user_upload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.util.SocialFieldCheckUtil", "com.ss.android.ugc.aweme.familiar.util.SocialFieldCheckUtil", "mobMetaInfoDiff", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                        SocialLog socialLog = SocialLog.LIZ;
                        StringBuilder sb2 = new StringBuilder("logid=");
                        sb2.append(aweme.getRequestId());
                        sb2.append(" aid=");
                        sb2.append(aweme.getAid());
                        sb2.append(" sec_uid=");
                        MetaInfoStruct metaInfoStruct5 = aweme.metaInfo;
                        if (metaInfoStruct5 != null) {
                            str4 = metaInfoStruct5.secUid;
                        } else {
                            str4 = null;
                        }
                        sb2.append(str4);
                        sb2.append(" source=");
                        MetaInfoStruct metaInfoStruct6 = aweme.metaInfo;
                        if (metaInfoStruct6 != null) {
                            lValueOf4 = Long.valueOf(metaInfoStruct6.source);
                        } else {
                            lValueOf4 = null;
                        }
                        sb2.append(lValueOf4);
                        sb2.append(" req_time=");
                        MetaInfoStruct metaInfoStruct7 = aweme.metaInfo;
                        if (metaInfoStruct7 != null) {
                            lValueOf5 = Long.valueOf(metaInfoStruct7.reqTime);
                        }
                        sb2.append(lValueOf5);
                        sb2.append(" has_generalLabel=");
                        if (aweme.generalLabel == null) {
                            str5 = "0";
                        } else {
                            str5 = ProfileManager.VERSION;
                        }
                        sb2.append(str5);
                        sb2.append(" has_relationLabel=");
                        if (aweme.getRelationLabel() != null) {
                            str7 = ProfileManager.VERSION;
                        }
                        sb2.append(str7);
                        socialLog.LIZLLL("meta_info_diff_user_upload", sb2.toString());
                    }
                }
            })) {
                return r5;
            }
            List<String> list = C403190Fkg.LIZ;
            ABManager aBManager = ABManager.getInstance();
            List<String> list2 = C403190Fkg.LIZ;
            List<String> list3 = (List) aBManager.getValueSafely(true, "social_field_aweme_list", 31744, List.class, list2);
            if (list3 != null) {
                list2 = list3;
            }
            Aweme defaultInstance = C02P3.LIZ;
            for (String serializedName : list2) {
                Aweme aweme = C02P3.LIZ;
                Intrinsics.checkNotNullParameter(defaultInstance, "defaultInstance");
                Intrinsics.checkNotNullParameter(serializedName, "serializedName");
                if (serializedName.length() != 0) {
                    try {
                        Field fieldLIZ = C02P3.LIZ(r5.getClass(), serializedName);
                        if (fieldLIZ != 0) {
                            fieldLIZ.setAccessible(true);
                            fieldLIZ.set(r5, fieldLIZ.get(defaultInstance));
                        }
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.uti.ref2", "resetField", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    }
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Custom deserialization took: ");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb.append(" ms");
            socialLog.LIZ("SocialAwemeTypeAdapterFactory", StringBuilderCache.release(sb));
            return r5;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, T t2) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.LIZ.write(out, t2);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Aweme.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        Intrinsics.checkNotNullExpressionValue(delegateAdapter, "getDelegateAdapter(...)");
        return new AwemeTypeAdapter(delegateAdapter);
    }
}
