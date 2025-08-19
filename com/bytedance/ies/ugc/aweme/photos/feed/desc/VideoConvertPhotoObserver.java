package com.bytedance.ies.ugc.aweme.photos.feed.desc;

import X.C1353540lDZ;
import X.C19896012mB;
import X.C19RT;
import X.C19TB;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes40.dex */
public final class VideoConvertPhotoObserver extends C19TB {
    public static final VideoConvertPhotoObserver LIZ = new VideoConvertPhotoObserver();
    public static final List<Reference<MensaContext>> LIZIZ = new ArrayList();

    @Override // X.C19TB
    public final void LIZ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnUi(new ALambdaS875S0100000_44(mContext, 37));
    }

    @Override // X.C19TB
    public final void LJFF(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnUi(new ALambdaS875S0100000_44(mContext, 38));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBarrageSwitchEvent(C1353540lDZ event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            return;
        }
        Iterator<Reference<MensaContext>> it = LIZIZ.iterator();
        while (it.hasNext()) {
            MensaContext mensaContext = it.next().get();
            if (mensaContext != null && TextUtils.equals(event.LIZJ, C19RT.LJ(mensaContext))) {
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reRender onBarrageSwitchEvent stateOn ");
                sb.append(event);
                sb.append(' ');
                if (awemeLIZIZ != null) {
                    aid = awemeLIZIZ.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
                mensaContext.getTransformEngine().LIZJ("barrage_mode_switch", mensaContext, null);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInfoChangedEvent(C19896012mB c19896012mB) {
        String str;
        Reference<MensaContext> next;
        MensaContext mensaContext;
        String aid;
        Aweme awemeLIZIZ;
        Integer numValueOf = null;
        if (c19896012mB != null && (str = c19896012mB.LIZ) != null && str.length() != 0) {
            Iterator<Reference<MensaContext>> it = LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    MensaContext mensaContext2 = next.get();
                    if (mensaContext2 != null && (awemeLIZIZ = C19RT.LIZIZ(mensaContext2)) != null) {
                        aid = awemeLIZIZ.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str, aid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Reference<MensaContext> reference = next;
            if (reference != null && (mensaContext = reference.get()) != null) {
                mensaContext.getTransformEngine().LIZJ("video_convert_photo", mensaContext, null);
                Aweme awemeLIZIZ2 = C19RT.LIZIZ(mensaContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryUpdateDesc onInfoChangedEvent ");
                sb.append(str);
                sb.append(' ');
                if (awemeLIZIZ2 != null) {
                    numValueOf = Integer.valueOf(awemeLIZIZ2.hashCode());
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
            }
        }
    }
}
