package com.ss.android.ugc.aweme.tools.draft.security.database.entity;

import X.C763280Tq7;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBFieldBuilder;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBIntField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBLongField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBTextField;

/* loaded from: classes11.dex */
public final class CreationXBizEntity extends BaseTableEntity {
    public static final C763280Tq7 Companion = new Object() { // from class: X.0Tq7
    };
    public final DBIntField action;
    public final DBTextField creationId;
    public final DBTextField event;
    public final DBIntField isConsumed;
    public final DBTextField primaryKey;
    public final DBTextField sessionId;
    public final DBLongField time;
    public final DBTextField type;

    public final DBIntField getAction() {
        return this.action;
    }

    public final DBTextField getCreationId() {
        return this.creationId;
    }

    public final DBTextField getEvent() {
        return this.event;
    }

    public final DBTextField getPrimaryKey() {
        return this.primaryKey;
    }

    public final DBTextField getSessionId() {
        return this.sessionId;
    }

    public final DBLongField getTime() {
        return this.time;
    }

    public final DBTextField getType() {
        return this.type;
    }

    public final DBIntField isConsumed() {
        return this.isConsumed;
    }

    public CreationXBizEntity() {
        super("events");
        DBFieldBuilder dBFieldBuilder = new DBFieldBuilder("primary_key");
        dBFieldBuilder.isPrimaryKey(true);
        dBFieldBuilder.allowNull(false);
        this.primaryKey = dBFieldBuilder.textField(null);
        DBFieldBuilder dBFieldBuilder2 = new DBFieldBuilder("creation_id");
        dBFieldBuilder2.allowNull(false);
        this.creationId = dBFieldBuilder2.textField(null);
        DBFieldBuilder dBFieldBuilder3 = new DBFieldBuilder("session_id");
        dBFieldBuilder3.allowNull(false);
        this.sessionId = dBFieldBuilder3.textField(null);
        DBFieldBuilder dBFieldBuilder4 = new DBFieldBuilder("event_time");
        dBFieldBuilder4.allowNull(false);
        this.time = dBFieldBuilder4.longField(null);
        DBFieldBuilder dBFieldBuilder5 = new DBFieldBuilder("type");
        dBFieldBuilder5.allowNull(false);
        this.type = dBFieldBuilder5.textField(null);
        DBFieldBuilder dBFieldBuilder6 = new DBFieldBuilder("action");
        dBFieldBuilder6.allowNull(false);
        this.action = dBFieldBuilder6.intField(null);
        DBFieldBuilder dBFieldBuilder7 = new DBFieldBuilder("event");
        dBFieldBuilder7.allowNull(false);
        this.event = dBFieldBuilder7.textField(null);
        DBFieldBuilder dBFieldBuilder8 = new DBFieldBuilder("is_consumed");
        dBFieldBuilder8.allowNull(false);
        this.isConsumed = dBFieldBuilder8.intField(0);
    }
}
