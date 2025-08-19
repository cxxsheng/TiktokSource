package com.ss.android.mannor.component.comment;

import X.C10789043s;
import X.C21493618xH;
import X.C21494318xO;
import X.C21503518ys;
import X.C21505818zF;
import X.InterfaceC21504618z3;
import X.InterfaceC21506818zP;
import X.InterfaceC877700YOn;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorCommentAreaView implements InterfaceC877700YOn {
    public final C21505818zF LIZ;
    public final ComponentData LIZIZ;
    public final String LIZJ;
    public View LIZLLL;
    public final Context LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final TextView LIZ() {
        return (TextView) this.LJIIIIZZ.getValue();
    }

    public final TextView LIZIZ() {
        return (TextView) this.LJII.getValue();
    }

    public final View LIZJ() {
        return (View) this.LJFF.getValue();
    }

    public final TextView LIZLLL() {
        return (TextView) this.LJI.getValue();
    }

    public final SmartCircleImageView LJ() {
        return (SmartCircleImageView) this.LJIIIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    @Override // X.InterfaceC877700YOn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View realView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.mannor.component.comment.MannorCommentAreaView.realView():android.view.View");
    }

    public final void LJFF(View view) {
        String str;
        if (view == null) {
            return;
        }
        C21493618xH c21493618xH = new C21493618xH();
        c21493618xH.LIZ(this.LIZ.LJIILL.LIZIZ);
        JSONObject jSONObject = new JSONObject();
        int id = view.getId();
        if (id == R.id.d_a_res_0x7f0a1fd4) {
            str = "commentLabel";
        } else if (id == R.id.d_c_res_0x7f0a1fd6) {
            str = "commentAvatar";
        } else if (id != R.id.d_b_res_0x7f0a1fd5 && id != R.id.d9__res_0x7f0a1fd3) {
            if (id == R.id.d9__res_0x7f0a1fd0) {
                str = "commentButton";
            } else if (id == R.id.d9_) {
                str = "commentClose";
            } else {
                str = "";
            }
        } else {
            str = "commentDesc";
        }
        JSONObject jSONObjectPut = jSONObject.put("click_position", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\"click_…etClickPosition(view.id))");
        c21493618xH.LIZLLL("1256", jSONObjectPut, new C21494318xO());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC877700YOn
    public final void sendEvent(String eventName, Object obj) {
        JSONObject jSONObject;
        String strOptString;
        TextView textViewLIZ;
        InterfaceC21504618z3 interfaceC21504618z3LJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (obj instanceof JSONObject) {
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        View view = this.LIZLLL;
        switch (eventName.hashCode()) {
            case -1101805141:
                eventName.equals("mannor.onViewInitialize");
                break;
            case -225936812:
                if (eventName.equals("mannor.onViewReset") && this.LJ != null) {
                    LJII(LIZJ(), this.LJ.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700dd), 0, false);
                    C10789043s.LIZ(LIZ());
                    C10789043s.LIZ(LIZLLL());
                    C10789043s.LIZ(LIZIZ());
                    C10789043s.LIZ(LJ());
                    break;
                }
                break;
            case -7582819:
                if (eventName.equals("mannor.onViewHide") && this.LJ != null) {
                    LJII(LIZJ(), this.LJ.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700dd), 360, false);
                    InterfaceC21506818zP interfaceC21506818zPLIZJ = this.LIZ.LIZJ(this.LIZJ);
                    if (interfaceC21506818zPLIZJ != null && (interfaceC21504618z3LJ = this.LIZ.LJ(this.LIZJ)) != null) {
                        interfaceC21504618z3LJ.LJIIJ(interfaceC21506818zPLIZJ);
                        break;
                    }
                }
                break;
            case -7255720:
                if (eventName.equals("mannor.onViewShow")) {
                    if (this.LJ != null) {
                        LJII(LIZJ(), 0, 360, true);
                    }
                    LJI(view, "default", "show");
                    break;
                }
                break;
            case 178204720:
                if (eventName.equals("mannor.onDownloadStatus") && jSONObject != null && (strOptString = jSONObject.optString("downloadStatus")) != null && strOptString.length() > 0 && (textViewLIZ = LIZ()) != null) {
                    textViewLIZ.setText(strOptString);
                    break;
                }
                break;
        }
    }

    public final void LJI(View view, String str, String str2) {
        C21503518ys c21503518ys = C21503518ys.LIZ;
        C21505818zF c21505818zF = this.LIZ;
        String str3 = this.LIZJ;
        JSONObject jSONObject = new JSONObject();
        c21503518ys.getClass();
        C21503518ys.LIZJ(c21505818zF, view, str3, str, str2, jSONObject);
    }

    public MannorCommentAreaView(C21505818zF mannorContextHolder, ComponentData componentData, String type) {
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = mannorContextHolder;
        this.LIZIZ = componentData;
        this.LIZJ = type;
        this.LJ = mannorContextHolder.LIZ;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 74));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 75));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 73));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 71));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 76));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 72));
    }

    public static void LJII(View view, int i, int i2, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z2;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i3 = marginLayoutParams.bottomMargin;
            if (i3 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (!z2) {
                    C10789043s.LIZIZ(i3, i, i2, view).start();
                }
            } else {
                if (!z2) {
                    return;
                }
                C10789043s.LIZIZ(i3, i, i2, view).start();
            }
        }
    }
}
