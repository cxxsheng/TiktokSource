package com.lynx.tasm.ui.image;

import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.MultiCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.Postprocessor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes30.dex */
public class MultiPostprocessor implements Postprocessor {
    public final List<Postprocessor> mPostprocessors;

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public String getName() {
        StringBuilder sb = new StringBuilder();
        for (Postprocessor postprocessor : this.mPostprocessors) {
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(postprocessor.getName());
        }
        sb.insert(0, "MultiPostProcessor (");
        sb.append(")");
        return sb.toString();
    }

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public CacheKey getPostprocessorCacheKey() {
        LinkedList linkedList = new LinkedList();
        Iterator<Postprocessor> it = this.mPostprocessors.iterator();
        while (it.hasNext()) {
            linkedList.push(it.next().getPostprocessorCacheKey());
        }
        return new MultiCacheKey(linkedList);
    }

    public MultiPostprocessor(List<Postprocessor> list) {
        this.mPostprocessors = new LinkedList(list);
    }

    public static Postprocessor from(List<Postprocessor> list) {
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                return new MultiPostprocessor(list);
            }
            return list.get(0);
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
        Bitmap bitmap2;
        CloseableReference<Bitmap> closeableReferenceProcess = null;
        try {
            CloseableReference closeableReferenceCloneOrNull = null;
            for (Postprocessor postprocessor : this.mPostprocessors) {
                if (closeableReferenceCloneOrNull != null) {
                    bitmap2 = (Bitmap) closeableReferenceCloneOrNull.get();
                } else {
                    bitmap2 = bitmap;
                }
                closeableReferenceProcess = postprocessor.process(bitmap2, platformBitmapFactory);
                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceCloneOrNull);
                closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceProcess);
            }
            return CloseableReference.cloneOrNull(closeableReferenceProcess);
        } finally {
            CloseableReference.closeSafely(closeableReferenceProcess);
        }
    }
}
