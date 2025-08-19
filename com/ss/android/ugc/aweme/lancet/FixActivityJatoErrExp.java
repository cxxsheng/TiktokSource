package com.ss.android.ugc.aweme.lancet;

import X.AbstractC392501Xs;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("fix_activity_jato_err")
/* loaded from: classes.dex */
public final class FixActivityJatoErrExp extends AbstractC392501Xs {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLE;
    public static final FixActivityJatoErrExp INSTANCE;
    public static final boolean isEnable;

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String kevaKey() {
        return "fix_activity_jato_err";
    }

    public static final boolean isEnable() {
        return isEnable;
    }

    static {
        FixActivityJatoErrExp fixActivityJatoErrExp = new FixActivityJatoErrExp();
        INSTANCE = fixActivityJatoErrExp;
        ENABLE = true;
        isEnable = fixActivityJatoErrExp.getValue().booleanValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public Boolean abValue() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_activity_jato_err", 31744, false));
    }
}
