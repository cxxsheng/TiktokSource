package org.eclipse.mat.parser.internal.util;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.eclipse.mat.hprof.HprofHeapObjectReader;
import org.eclipse.mat.hprof.HprofIndexBuilder;
import org.eclipse.mat.parser.IIndexBuilder;
import org.eclipse.mat.parser.IObjectReader;
import org.eclipse.mat.snapshot.SnapshotFormat;

/* loaded from: classes49.dex */
public class ParserRegistry {
    public static ParserRegistry instance = new ParserRegistry();
    public List<Parser> parsers = new ArrayList();

    public static class Parser {
        public String id;
        public IIndexBuilder indexBuilder;
        public IObjectReader objectReader;
        public Pattern[] patterns;
        public SnapshotFormat snapshotFormat;

        public String getId() {
            return this.id;
        }

        public IIndexBuilder getIndexBuilder() {
            return this.indexBuilder;
        }

        public IObjectReader getObjectReader() {
            return this.objectReader;
        }

        public SnapshotFormat getSnapshotFormat() {
            return this.snapshotFormat;
        }

        public String getUniqueIdentifier() {
            return this.id;
        }

        public Parser(String str, SnapshotFormat snapshotFormat, IObjectReader iObjectReader, IIndexBuilder iIndexBuilder) {
            this.id = str;
            this.snapshotFormat = snapshotFormat;
            this.patterns = new Pattern[snapshotFormat.getFileExtensions().length];
            for (int i = 0; i < snapshotFormat.getFileExtensions().length; i++) {
                Pattern[] patternArr = this.patterns;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("(.*\\.)((?i)");
                sb.append(snapshotFormat.getFileExtensions()[i]);
                sb.append(")(\\.[0-9]*)?");
                patternArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
            }
            this.objectReader = iObjectReader;
            this.indexBuilder = iIndexBuilder;
        }
    }

    public static List<Parser> allParsers() {
        return instance.parsers;
    }

    static {
        addParser("hprof", "hprof", new String[]{"hprof", "bin"}, new HprofHeapObjectReader(), new HprofIndexBuilder());
    }

    public static Parser lookupParser(String str) {
        for (Parser parser : instance.parsers) {
            if (str.equals(parser.getUniqueIdentifier())) {
                return parser;
            }
        }
        return null;
    }

    public static List<Parser> matchParser(String str) {
        ArrayList arrayList = new ArrayList();
        for (Parser parser : instance.parsers) {
            Pattern[] patternArr = parser.patterns;
            int length = patternArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (patternArr[i].matcher(str).matches()) {
                    arrayList.add(parser);
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static void addParser(String str, String str2, String[] strArr, IObjectReader iObjectReader, IIndexBuilder iIndexBuilder) {
        instance.parsers.add(new Parser(str, new SnapshotFormat(str2, strArr), iObjectReader, iIndexBuilder));
    }
}
