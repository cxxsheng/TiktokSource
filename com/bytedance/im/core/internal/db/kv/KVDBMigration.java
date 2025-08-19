package com.bytedance.im.core.internal.db.kv;

import com.bytedance.im.core.internal.db.migrate.AbsDBMigration;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class KVDBMigration extends AbsDBMigration {
    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final Map<String, String> p3() {
        return n3();
    }

    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final String q3() {
        String oldDBNameMayEncrypted = getIMDBHelper().getOldDBNameMayEncrypted();
        Intrinsics.checkNotNullExpressionValue(oldDBNameMayEncrypted, "getOldDBNameMayEncrypted(...)");
        return oldDBNameMayEncrypted;
    }

    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final String r3() {
        String password = getIMDBHelper().getPassword();
        Intrinsics.checkNotNullExpressionValue(password, "getPassword(...)");
        return password;
    }

    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final String s3() {
        return ((BaseIMDBHelper) getInstance(KVDBHelper.class)).E3();
    }

    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final String t3() {
        return ((BaseIMDBHelper) getInstance(KVDBHelper.class)).getPassword();
    }

    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final Map<String, String> n3() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("message_kv", "message_kv"), TuplesKt.to("conversation_kv", "conversation_kv"), TuplesKt.to("conversation_core_ext", "conversation_core_ext"), TuplesKt.to("conversation_setting_ext", "conversation_setting_ext"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KVDBMigration(IMSdkContext context) {
        super(context, "KvDb");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.internal.db.migrate.AbsDBMigration
    public final void w3(ISQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        ((BaseIMDBHelper) getInstance(KVDBHelper.class)).onCreate(db);
    }
}
