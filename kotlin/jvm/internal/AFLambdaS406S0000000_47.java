package kotlin.jvm.internal;

import X.AbstractC2222311Bre;
import X.C1920030zxG;
import X.C2217181BjN;
import X.C2228541C4b;
import X.C2228551C4c;
import android.database.Cursor;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.bytedance.android.ug.legacy.material.userservey.SurveyBannerHelper;
import com.bytedance.android.ug.legacy.material.userservey.SurveyBannerHelper$timeSchedule$1$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public class AFLambdaS406S0000000_47 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(14);
    public final int $t;

    public static AFLambdaS406S0000000_47 get$arr$(int i) {
        AFLambdaS406S0000000_47 aFLambdaS406S0000000_47 = (AFLambdaS406S0000000_47) arr$.get(i);
        if (aFLambdaS406S0000000_47 != null) {
            return aFLambdaS406S0000000_47;
        }
        arr$.compareAndSet(i, null, new AFLambdaS406S0000000_47(i));
        return (AFLambdaS406S0000000_47) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS406S0000000_47(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        C2217181BjN it = (C2217181BjN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        AbstractC2222311Bre it = (AbstractC2222311Bre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getViewType();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        return Boolean.valueOf(((IDragonLine) obj).retainInRelayout());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        View viewParent = (View) obj;
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Object tag = viewParent.getTag(R.id._4ta_res_0x7f0ac7b4);
        if (tag instanceof LifecycleOwner) {
            return (LifecycleOwner) tag;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        C2228541C4b it = (C2228541C4b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZ);
        sb.append('=');
        sb.append(it.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        boolean z;
        if (((AbsMarkingLine) obj).getParentParagraph().getType() != IDragonParagraph.Type.TITLE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        C2217181BjN it = (C2217181BjN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ(), "fakePage"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Navigation.LIZ.getClass();
        Object tag = it.getTag(R.id.ry1);
        if (tag instanceof WeakReference) {
            return (NavController) ((Reference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.AFLambdaS406S0000000_47 r1, java.lang.Object r2) {
        /*
            java.io.File r2 = (java.io.File) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2.isFile()
            if (r0 == 0) goto L21
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper.LJII
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper.LJII
            java.lang.String r0 = kotlin.io.FilesKt.getExtension(r2)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L21
            r0 = 1
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L21:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS406S0000000_47.invoke$11(kotlin.jvm.internal.AFLambdaS406S0000000_47, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        Boolean bool = (Boolean) obj;
        if (SurveyBannerHelper.LIZLLL == null) {
            Disposable disposable = SurveyBannerHelper.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            SurveyBannerHelper.LIZJ = null;
        }
        if (bool.booleanValue()) {
            PthreadTimer pthreadTimer = SurveyBannerHelper.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
        } else {
            long j = SurveyBannerHelper.LJFF;
            C1920030zxG c1920030zxG = SurveyBannerHelper.LIZLLL;
            PthreadTimer pthreadTimer2 = SurveyBannerHelper.LJ;
            if (pthreadTimer2 != null) {
                pthreadTimer2.cancel();
            }
            if (c1920030zxG != null) {
                PthreadTimer pthreadTimer3 = new PthreadTimer("SurveyBannerHelper");
                SurveyBannerHelper.LJ = pthreadTimer3;
                pthreadTimer3.schedule(new SurveyBannerHelper$timeSchedule$1$1(j, c1920030zxG), j);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Cursor cursor = (Cursor) obj;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(0)");
            String string2 = cursor.getString(1);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(1)");
            String string3 = cursor.getString(2);
            Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(2)");
            int i = cursor.getInt(3);
            long j = cursor.getLong(4);
            String string4 = cursor.getString(5);
            Intrinsics.checkNotNullExpressionValue(string4, "cursor.getString(5)");
            if (cursor.getInt(6) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (cursor.getInt(7) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cursor.getInt(8) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (cursor.getInt(9) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            arrayList.add(new C2228541C4b(string, string2, string3, i, j, string4, z, z2, z3, z4, cursor.getLong(10), cursor.getLong(11)));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS406S0000000_47 aFLambdaS406S0000000_47, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Cursor cursor = (Cursor) obj;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(0)");
            String string2 = cursor.getString(1);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(1)");
            String string3 = cursor.getString(2);
            Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(2)");
            int i = cursor.getInt(3);
            long j = cursor.getLong(4);
            String string4 = cursor.getString(5);
            Intrinsics.checkNotNullExpressionValue(string4, "cursor.getString(5)");
            if (cursor.getInt(6) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (cursor.getInt(7) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cursor.getInt(8) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (cursor.getInt(9) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            arrayList.add(new C2228551C4c(string, string2, string3, i, j, string4, z, z2, z3, z4, cursor.getLong(10), cursor.getLong(11)));
        }
        return arrayList;
    }
}
