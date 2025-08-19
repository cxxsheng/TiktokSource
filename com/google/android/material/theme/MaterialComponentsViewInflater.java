package com.google.android.material.theme;

import X.C2233141CLt;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.button.MaterialButton;

/* loaded from: classes13.dex */
public class MaterialComponentsViewInflater extends C2233141CLt {
    @Override // X.C2233141CLt
    public AppCompatButton createButton(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }
}
