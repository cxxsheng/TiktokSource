package com.bytedance.ug.sdk.tools.debug.api.model;

import X.C1CVK;
import android.widget.CompoundButton;
import androidx.core.view.ViewCompat;

/* loaded from: classes43.dex */
public class SwitchEntity extends SimpleEntity {
    public boolean LIZIZ;
    public C1CVK LIZJ;
    public final int LIZLLL = ViewCompat.MEASURED_STATE_MASK;
    public CharSequence LJ;
    public CharSequence LJFF;

    public CharSequence getInfo() {
        return this.LJFF;
    }

    public CompoundButton.OnCheckedChangeListener getOnCheckedChangeListener() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ug.sdk.tools.debug.api.model.SimpleEntity
    public CharSequence getTitle() {
        return this.LJ;
    }

    @Override // com.bytedance.ug.sdk.tools.debug.api.model.SimpleEntity
    public int getTitleColor() {
        return this.LIZLLL;
    }

    public boolean isChecked() {
        return this.LIZIZ;
    }

    public SwitchEntity setChecked(boolean z) {
        this.LIZIZ = z;
        return this;
    }

    public SwitchEntity setInfo(CharSequence charSequence) {
        this.LJFF = charSequence;
        return this;
    }

    @Override // com.bytedance.ug.sdk.tools.debug.api.model.SimpleEntity
    public SwitchEntity setTitle(CharSequence charSequence) {
        this.LJ = charSequence;
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CVK] */
    public SwitchEntity setOnCheckedChangeListener(final CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.LIZJ = new CompoundButton.OnCheckedChangeListener() { // from class: X.1CVK
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (!compoundButton.isPressed()) {
                    return;
                }
                this.b.LIZIZ = z;
                onCheckedChangeListener.onCheckedChanged(compoundButton, z);
            }
        };
        return this;
    }

    @Override // com.bytedance.ug.sdk.tools.debug.api.model.SimpleEntity
    public final /* bridge */ /* synthetic */ SimpleEntity setTitle(CharSequence charSequence) {
        setTitle(charSequence);
        return this;
    }
}
