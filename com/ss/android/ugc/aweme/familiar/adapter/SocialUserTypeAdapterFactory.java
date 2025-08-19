package com.ss.android.ugc.aweme.familiar.adapter;

import X.C02P3;
import X.C407950FsM;
import com.bytedance.ies.abmock.ABManager;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes21.dex */
public final class SocialUserTypeAdapterFactory implements TypeAdapterFactory {

    public static final class UserTypeAdapter<T> extends TypeAdapter<T> {
        public final TypeAdapter<T> LIZ;

        public UserTypeAdapter(TypeAdapter<T> delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.LIZ = delegate;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final T com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            T tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(reader);
            if (!(tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ instanceof User) || tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ == null) {
                return null;
            }
            List<String> list = C407950FsM.LIZ;
            ABManager aBManager = ABManager.getInstance();
            List<String> list2 = C407950FsM.LIZ;
            List<String> list3 = (List) aBManager.getValueSafely(true, "social_field_user_list", 31744, List.class, list2);
            if (list3 != null) {
                list2 = list3;
            }
            Aweme aweme = C02P3.LIZ;
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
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
        if (!User.class.isAssignableFrom(type.getRawType()) || Random.Default.nextInt(0, 1000) < ABManager.getInstance().getIntValue(true, "social_field_user_opt_percent", 31744, 0)) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        Intrinsics.checkNotNullExpressionValue(delegateAdapter, "getDelegateAdapter(...)");
        return new UserTypeAdapter(delegateAdapter);
    }
}
