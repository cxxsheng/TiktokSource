package com.ss.android.ugc.aweme.aggregation.story.experiment;

import X.C0W3Q;
import X.C19VY;
import X.C19VZ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("new_story_settings")
/* loaded from: classes40.dex */
public final class FamiliarStory24Settings {

    @Group(isDefault = true, value = "默认值")
    public static final C19VY LIZ;
    public static final Lazy LIZIZ;

    public static C0W3Q LIZ() {
        C19VY c19vy = (C19VY) LIZIZ.getValue();
        if (c19vy != null) {
            return c19vy.LIZLLL();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.19VZ] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.19VZ] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.19VZ] */
    static {
        C19VY c19vy = new C19VY();
        c19vy.LJIIJ(new C0W3Q());
        c19vy.LJFF();
        c19vy.LJIIL();
        c19vy.LJIIJJI();
        c19vy.LJIIIZ();
        c19vy.LJI(5000);
        c19vy.LJIIIIZZ();
        ?? r1 = new Object() { // from class: X.19VZ

            @SerializedName("name")
            public String LIZ;

            @SerializedName("label")
            public String LIZIZ;

            public final void LIZ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZIZ(String str) {
                this.LIZ = str;
            }
        };
        r1.LIZIZ("[看]");
        r1.LIZ("[看][看][看]");
        ?? r12 = new Object() { // from class: X.19VZ

            @SerializedName("name")
            public String LIZ;

            @SerializedName("label")
            public String LIZIZ;

            public final void LIZ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZIZ(String str) {
                this.LIZ = str;
            }
        };
        r12.LIZIZ("[笑哭]");
        r12.LIZ("[笑哭][笑哭][笑哭]");
        ?? r13 = new Object() { // from class: X.19VZ

            @SerializedName("name")
            public String LIZ;

            @SerializedName("label")
            public String LIZIZ;

            public final void LIZ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZIZ(String str) {
                this.LIZ = str;
            }
        };
        r13.LIZIZ("[鼓掌]");
        r13.LIZ("[鼓掌][鼓掌][鼓掌]");
        c19vy.LJII(new C19VZ[]{r1, r12, r13});
        LIZ = c19vy;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(201));
    }
}
