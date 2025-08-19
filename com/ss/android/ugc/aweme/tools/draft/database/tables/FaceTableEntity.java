package com.ss.android.ugc.aweme.tools.draft.database.tables;

import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBFieldBuilder;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBIntField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBTextField;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Deprecated;

@Deprecated(message = "老草稿使用过，已经废弃")
/* loaded from: classes11.dex */
public final class FaceTableEntity extends BaseTableEntity {
    public final DBIntField dateAdded;
    public final DBTextField face;
    public final DBIntField height;
    public final DBTextField originalPath;
    public final DBIntField width;

    public final DBIntField getDateAdded() {
        return this.dateAdded;
    }

    public final DBTextField getFace() {
        return this.face;
    }

    public final DBIntField getHeight() {
        return this.height;
    }

    public final DBTextField getOriginalPath() {
        return this.originalPath;
    }

    public final DBIntField getWidth() {
        return this.width;
    }

    public FaceTableEntity() {
        super("face");
        DBFieldBuilder dBFieldBuilder = new DBFieldBuilder(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        dBFieldBuilder.isPrimaryKey(true);
        dBFieldBuilder.allowNull(false);
        this.face = dBFieldBuilder.textField(null);
        DBFieldBuilder dBFieldBuilder2 = new DBFieldBuilder("origin_path");
        dBFieldBuilder2.allowNull(false);
        this.originalPath = dBFieldBuilder2.textField(null);
        this.width = new DBFieldBuilder("width").intField(0);
        this.height = new DBFieldBuilder("height").intField(0);
        this.dateAdded = new DBFieldBuilder("date_added").intField(0);
    }
}
