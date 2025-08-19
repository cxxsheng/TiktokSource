package com.bytedance.ies.dmt.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;

/* loaded from: classes22.dex */
public class DmtDefaultStatus {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public Drawable LIZLLL;
    public CharSequence LJ;
    public CharSequence LJFF;
    public int LJI;
    public ButtonStyle LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public View.OnClickListener LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;

    public static class Builder {
        public final DmtDefaultStatus LIZ = new DmtDefaultStatus();
        public final Context LIZIZ;

        public DmtDefaultStatus build() {
            return this.LIZ;
        }

        public Builder needLimitedRefreshWhenFestival() {
            this.LIZ.LJIIIZ = true;
            return this;
        }

        public final void LIZIZ(CharSequence charSequence) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LJFF = charSequence;
            dmtDefaultStatus.LJIILL = true;
        }

        public final void LIZJ(String str) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LJFF = str;
            dmtDefaultStatus.LJIILL = true;
        }

        public final void LJFF(String str) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LJ = str;
            dmtDefaultStatus.LJIILJJIL = true;
        }

        public Builder placeHolderDrawable(Drawable drawable) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LIZLLL = drawable;
            dmtDefaultStatus.LJIILIIL = true;
            return this;
        }

        public Builder desc(int i) {
            this.LIZ.LJFF = this.LIZIZ.getString(i);
            this.LIZ.LJIILL = true;
            return this;
        }

        public Builder(Context context) {
            this.LIZIZ = context.getApplicationContext();
        }

        public final void LIZLLL(int i) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LIZJ = i;
            dmtDefaultStatus.LIZLLL = this.LIZIZ.getResources().getDrawable(i);
            this.LIZ.LJIILIIL = true;
        }

        public Builder title(int i) {
            this.LIZ.LJ = this.LIZIZ.getString(i);
            if (!TextUtils.isEmpty(this.LIZ.LJ)) {
                this.LIZ.LJIILJJIL = true;
                return this;
            }
            throw new IllegalArgumentException("title should not be empty string!");
        }

        public final void LJ(int i, int i2) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LIZIZ = i2;
            dmtDefaultStatus.LIZ = i;
        }

        public final void LIZ(ButtonStyle buttonStyle, String str, View.OnClickListener onClickListener) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LJII = buttonStyle;
            dmtDefaultStatus.LJIIIIZZ = str;
            dmtDefaultStatus.LJIIJ = onClickListener;
            dmtDefaultStatus.LJIJ = true;
        }

        public Builder button(ButtonStyle buttonStyle, int i, View.OnClickListener onClickListener) {
            DmtDefaultStatus dmtDefaultStatus = this.LIZ;
            dmtDefaultStatus.LJII = buttonStyle;
            dmtDefaultStatus.LJIIIIZZ = this.LIZIZ.getString(i);
            DmtDefaultStatus dmtDefaultStatus2 = this.LIZ;
            dmtDefaultStatus2.LJIIJ = onClickListener;
            dmtDefaultStatus2.LJIJ = true;
            return this;
        }
    }
}
