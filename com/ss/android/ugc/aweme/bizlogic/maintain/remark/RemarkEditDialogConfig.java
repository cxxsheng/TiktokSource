package com.ss.android.ugc.aweme.bizlogic.maintain.remark;

import X.C10YO;
import X.C10YP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class RemarkEditDialogConfig implements Serializable {
    public static final C10YO Companion = new Object() { // from class: X.10YO
    };
    public final transient C10YP a;
    public final Function1<User, String> autoFillContactNameSetter;
    public final boolean byManual;
    public String contactName;
    public final boolean isAutoFillContactName;
    public Function2<? super String, ? super String, Unit> onRemarkSuccess;
    public final String scene;
    public User user;

    public final Function1<User, String> getAutoFillContactNameSetter() {
        return this.autoFillContactNameSetter;
    }

    public final boolean getByManual() {
        return this.byManual;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final Function2<String, String, Unit> getOnRemarkSuccess() {
        return this.onRemarkSuccess;
    }

    public final C10YP getRemarkEditDialogListener() {
        return this.a;
    }

    public final String getScene() {
        return this.scene;
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean isAutoFillContactName() {
        return this.isAutoFillContactName;
    }

    @Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RemarkEditDialogConfig.build()", imports = {""}))
    public static final class Builder {
        public User LIZ;
        public C10YP LIZIZ;
        public String LIZJ;
        public boolean LIZLLL;
        public Function1<? super User, String> LJ = AFLambdaS353S0000000_1.get$arr$(80);
        public boolean LJFF = true;
        public Function2<? super String, ? super String, Unit> LJI;

        public final RemarkEditDialogConfig LIZ() {
            return new RemarkEditDialogConfig(this, null);
        }
    }

    @JvmStatic
    public static final RemarkEditDialogConfig build() {
        Companion.getClass();
        return new Builder().LIZ();
    }

    public String toString() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            scene=");
        sb.append(this.scene);
        sb.append(",\n            uid=");
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(",\n            contactName=");
        sb.append(this.contactName);
        sb.append(",\n            isAutoFillContactName=");
        sb.append(this.isAutoFillContactName);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public final void setContactName(String str) {
        this.contactName = str;
    }

    public final void setOnRemarkSuccess(Function2<? super String, ? super String, Unit> function2) {
        this.onRemarkSuccess = function2;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    @JvmStatic
    public static final RemarkEditDialogConfig build(Function1<? super Builder, Unit> block) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        block.invoke(builder);
        return builder.LIZ();
    }

    public RemarkEditDialogConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        builder.getClass();
        this.scene = "unknown";
        this.a = builder.LIZIZ;
        this.isAutoFillContactName = builder.LIZLLL;
        this.autoFillContactNameSetter = builder.LJ;
        this.byManual = builder.LJFF;
        this.user = builder.LIZ;
        this.contactName = builder.LIZJ;
        this.onRemarkSuccess = builder.LJI;
    }
}
